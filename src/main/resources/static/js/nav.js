// 加载用户列表（管理员）
function loadUserList(page = 1) {
    $.ajax({
        url: '/admin/user/list',
        type: 'GET',
        data: { page: page, size: 10 },
        dataType: 'json',
        success: function(res) {
            if (res.code !== 200) {
                alert(res.msg);
                return;
            }

            const tbody = $('#userTableBody');
            tbody.empty();
            res.data.users.forEach(user => {
                tbody.append(`
                    <tr>
                        <td><input type="checkbox" class="checkItem" value="${user.userId}"></td>
                        <td>${user.userId}</td>
                        <td>${user.userName}</td>
                        <td>${user.phone}</td>
                        <td>${user.identify}</td>
                        <td>${formatTime(user.createTime)}</td>
                        <td>
                            <button class="btn btn-warning btn-mini" onclick="editUser(${user.userId})">
                                <i class="icon-pencil"></i> 编辑
                            </button>
                            <button class="btn btn-danger btn-mini" onclick="deleteUser(${user.userId})">
                                <i class="icon-trash"></i> 删除
                            </button>
                        </td>
                    </tr>
                `);
            });

            // 渲染分页
            renderPagination(res.data.total, page, 'pagination');
        }
    });
}

// 加载最近上传文档（教师）
function loadRecentDocuments(page = 1) {
    $.ajax({
        url: '/teacher/file/recent',
        type: 'GET',
        data: { page: page, size: 10 },
        dataType: 'json',
        success: function(res) {
            if (res.code !== 200) {
                alert(res.msg);
                return;
            }

            const tbody = $('#recentDocumentsTableBody');
            tbody.empty();
            res.data.files.forEach(file => {
                tbody.append(`
                    <tr>
                        <td><input type="checkbox" class="checkItem" value="${file.fileId}"></td>
                        <td>${file.fileId}</td>
                        <td>${file.fileName}</td>
                        <td>${(file.fileSize / 1024).toFixed(2)} KB</td>
                        <td>${formatTime(file.createTime)}</td>
                        <td>
                            <button class="btn btn-warning btn-mini" onclick="editDocument(${file.fileId})">
                                <i class="icon-pencil"></i> 编辑
                            </button>
                            <button class="btn btn-danger btn-mini" onclick="deleteDocument(${file.fileId})">
                                <i class="icon-trash"></i> 删除
                            </button>
                            <button class="btn btn-info btn-mini" onclick="downloadDocument(${file.fileId})">
                                <i class="icon-download"></i> 下载
                            </button>
                        </td>
                    </tr>
                `);
            });

            // 渲染分页
            renderPagination(res.data.total, page, 'recentDocumentsPagination');
        }
    });
}

// 加载全部文档（教师）
function loadAllDocuments(page = 1) {
    $.ajax({
        url: '/teacher/file/list',
        type: 'GET',
        data: { page: page, size: 10 },
        dataType: 'json',
        success: function(res) {
            if (res.code !== 200) {
                alert(res.msg);
                return;
            }

            const tbody = $('#allDocumentsTableBody');
            tbody.empty();
            res.data.files.forEach(file => {
                tbody.append(`
                    <tr>
                        <td><input type="checkbox" class="checkItem" value="${file.fileId}"></td>
                        <td>${file.fileId}</td>
                        <td>${file.fileName}</td>
                        <td>${(file.fileSize / 1024).toFixed(2)} KB</td>
                        <td>${formatTime(file.createTime)}</td>
                        <td>${formatTime(file.corrTime)}</td>
                        <td>
                            <button class="btn btn-warning btn-mini" onclick="editDocument(${file.fileId})">
                                <i class="icon-pencil"></i> 编辑
                            </button>
                            <button class="btn btn-danger btn-mini" onclick="deleteDocument(${file.fileId})">
                                <i class="icon-trash"></i> 删除
                            </button>
                            <button class="btn btn-info btn-mini" onclick="downloadDocument(${file.fileId})">
                                <i class="icon-download"></i> 下载
                            </button>
                        </td>
                    </tr>
                `);
            });

            // 渲染分页
            renderPagination(res.data.total, page, 'allDocumentsPagination');
        }
    });
}

// 加载全部文档（学生）
function loadStudentAllDocuments(page = 1) {
    $.ajax({
        url: '/student/file/list',
        type: 'GET',
        data: { page: page, size: 10 },
        dataType: 'json',
        success: function(res) {
            if (res.code !== 200) {
                alert(res.msg);
                return;
            }

            const tbody = $('#allDocumentsTableBody');
            tbody.empty();
            res.data.files.forEach(file => {
                tbody.append(`
                    <tr>
                        <td>${file.fileId}</td>
                        <td>${file.fileName}</td>
                        <td>${(file.fileSize / 1024).toFixed(2)} KB</td>
                        <td>${formatTime(file.createTime)}</td>
                        <td>${formatTime(file.corrTime)}</td>
                        <td>
                            <button class="btn btn-info btn-mini" onclick="downloadDocument(${file.fileId})">
                                <i class="icon-download"></i> 下载
                            </button>
                        </td>
                    </tr>
                `);
            });

            // 渲染分页
            renderPagination(res.data.total, page, 'allDocumentsPagination');
        }
    });
}

// 加载下载文档（学生）
function loadDownloadedDocuments(page = 1) {
    $.ajax({
        url: '/student/download/list',
        type: 'GET',
        data: { page: page, size: 10 },
        dataType: 'json',
        success: function(res) {
            if (res.code !== 200) {
                alert(res.msg);
                return;
            }

            const tbody = $('#downloadedTableBody');
            tbody.empty();
            res.data.downloadFiles.forEach(file => {
                tbody.append(`
                    <tr>
                        <td>${file.fileId}</td>
                        <td>${file.fileName}</td>
                        <td>${(file.fileSize / 1024).toFixed(2)} KB</td>
                        <td>${formatTime(file.downloadTime)}</td>
                        <td>
                            <button class="btn btn-info btn-mini" onclick="downloadDocument(${file.fileId})">
                                <i class="icon-download"></i> 下载
                            </button>
                        </td>
                    </tr>
                `);
            });

            // 渲染分页
            renderPagination(res.data.total, page, 'downloadedPagination');
        }
    });
}

// 其他函数（addUser、editUser、deleteUser、addDocument等）
// ...

// 时间格式化
function formatTime(time) {
    return new Date(time).toLocaleString('zh-CN', {
        year: 'numeric', month: '2-digit', day: '2-digit',
        hour: '2-digit', minute: '2-digit', second: '2-digit'
    });
}

// 渲染分页
function renderPagination(total, currentPage, paginationId) {
    const pagination = $('#' + paginationId);
    pagination.empty();
    const totalPages = Math.ceil(total / 10);

    // 上一页
    if (currentPage > 1) {
        pagination.append(`
            <li>
                <a href="#" onclick="load${paginationId.replace('Pagination', '')}(${currentPage - 1})">上一页</a>
            </li>
        `);
    }

    // 页码
    for (let i = 1; i <= totalPages; i++) {
        pagination.append(`
            <li class="${i === currentPage ? 'active' : ''}">
                <a href="#" onclick="load${paginationId.replace('Pagination', '')}(${i})">${i}</a>
            </li>
        `);
    }

    // 下一页
    if (currentPage < totalPages) {
        pagination.append(`
            <li>
                <a href="#" onclick="load${paginationId.replace('Pagination', '')}(${currentPage + 1})">下一页</a>
            </li>
        `);
    }
}