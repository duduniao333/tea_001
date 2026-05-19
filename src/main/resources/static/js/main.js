// 全选/取消全选
function toggleAll(source) {
    const checkboxes = document.querySelectorAll('.row-check');
    checkboxes.forEach(cb => cb.checked = source.checked);
    updateSelection();
}

// 更新选择状态
function updateSelection() {
    const checkboxes = document.querySelectorAll('.row-check:checked');
    const count = checkboxes.length;
    const info = document.getElementById('selectionInfo');
    const countEl = document.getElementById('selectionCount');
    const selectAll = document.getElementById('selectAll');
    const total = document.querySelectorAll('.row-check').length;

    // 显示/隐藏选择信息
    if (count > 0) {
        info.style.display = 'flex';
        countEl.textContent = `已选择 ${count} 项`;
    } else {
        info.style.display = 'none';
    }

    // 自动控制全选框状态
    selectAll.checked = count > 0 && count === total;
}

// 清除所有选择
function clearSelection() {
    document.querySelectorAll('.row-check').forEach(cb => cb.checked = false);
    document.getElementById('selectAll').checked = false;
    updateSelection();
}

// 获取选中的ID数组
function getSelectedIds() {
    return Array.from(document.querySelectorAll('.row-check:checked'))
        .map(cb => cb.value)
        .filter(id => id);
}

// 删除单个教师（安全、防重复点击）
function deleteStaff(id) {
    if (!confirm('确定要删除该教师信息吗？此操作不可恢复！')) return;

    // 防止重复点击
    const btn = event?.target;
    if (btn) btn.disabled = true;

    fetch(`/delete/${id}`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' }
    })
    .then(res => {
        if (!res.ok) throw new Error('请求异常');
        return res.json();
    })
    .then(data => {
        if (data.success) {
            alert('删除成功');
            window.location.reload();
        } else {
            alert('删除失败：' + (data.msg || '未知错误'));
            if (btn) btn.disabled = false;
        }
    })
    .catch(err => {
        alert('删除失败，网络或服务器异常');
        if (btn) btn.disabled = false;
        console.error(err);
    });
}

// 批量删除（更健壮）
function batchDelete() {
    const ids = getSelectedIds();
    if (ids.length === 0) {
        alert('请先选择要删除的教师');
        return;
    }

    if (!confirm(`确定要删除选中的 ${ids.length} 名教师吗？此操作不可恢复！`)) return;

    fetch('/batch-delete', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ ids })
    })
    .then(res => {
        if (!res.ok) throw new Error('请求失败');
        return res.json();
    })
    .then(data => {
        if (data.success) {
            alert(`成功删除 ${data.count || ids.length} 条记录`);
            window.location.reload();
        } else {
            alert('批量删除失败：' + (data.msg || '未知错误'));
        }
    })
    .catch(err => {
        alert('批量删除失败，请检查网络或服务器');
        console.error(err);
    });
}

// 显示批量导入弹窗
function showBatchInsert() {
    document.getElementById('batchInsertModal').classList.add('show');
    const result = document.getElementById('batchResult');
    result.textContent = '';
    result.className = 'result-msg';
}

// 关闭批量导入弹窗
function closeBatchInsert() {
    document.getElementById('batchInsertModal').classList.remove('show');
}

// 批量导入提交（健壮性大幅提升）
function submitBatchInsert() {
    const csvText = document.getElementById('csvData').value.trim();
    if (!csvText) {
        showBatchResult('请输入数据', 'error');
        return;
    }

    // 按行解析，过滤空行
    const lines = csvText.split('\n').map(line => line.trim()).filter(Boolean);
    const staffList = [];

    for (const line of lines) {
        const parts = line.split(',');
        if (parts.length < 3) continue; // 至少要有单位、部门、姓名

        staffList.push({
            unit: parts[0] || '',
            department: parts[1] || '',
            name: parts[2] || '',
            gender: parts[3] || '',
            ethnicity: parts[4] || '',
            birthDate: parts[5] || null,
            workDate: parts[6] || null,
            education: parts[7] || '',
            graduateSchool: parts[8] || '',
            major: parts[9] || '',
            degree: parts[10] || '',
            title: parts[11] || '',
            titleDate: parts[12] || null,
            politicalPost: parts[13] || '',
            postDate: parts[14] || null,
            adminLevel: parts[15] || '',
            levelDate: parts[16] || null,
            staffType: parts[17] || '',
            politicalStatus: parts[18] || ''
        });
    }

    if (staffList.length === 0) {
        showBatchResult('未能解析到有效数据', 'error');
        return;
    }

    // 发送请求
    fetch('/batch-insert', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(staffList)
    })
    .then(res => {
        if (!res.ok) throw new Error('服务器异常');
        return res.json();
    })
    .then(data => {
        if (data.success) {
            showBatchResult(`成功导入 ${data.count} 条记录`, 'success');
            document.getElementById('csvData').value = '';
            setTimeout(() => window.location.reload(), 1500);
        } else {
            showBatchResult('导入失败：' + (data.msg || '格式错误'), 'error');
        }
    })
    .catch(err => {
        showBatchResult('请求失败，请检查网络或重试', 'error');
        console.error(err);
    });
}

// 显示导入结果提示
function showBatchResult(msg, type) {
    const el = document.getElementById('batchResult');
    el.textContent = msg;
    el.className = `result-msg ${type}`;
}

// 设置筛选ID
function setFilterIds() {
    const ids = getSelectedIds();
    document.getElementById('filterIds').value = ids.join(',');
}

// 跳转到统计页面
function goToStatistics() {
    const ids = getSelectedIds();
    let url = '/statistics';
    if (ids.length > 0) {
        url += '?ids=' + ids.join(',');
    }
    window.location.href = url;
}