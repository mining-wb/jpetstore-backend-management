$(document).ready(function() {
    // 使用事件委托处理动态内容
    $(document).on('click', '.completeButton', function(e) {
        e.preventDefault(); // 阻止默认跳转行为

        // 从href解析参数
        const url = new URL(this.href);
        const orderId = url.searchParams.get('orderId');
        const username = url.searchParams.get('username');

        // 发送异步请求
        $.ajax({
            url: this.href,
            type: 'GET',
            success: function(response) {
                if (response.status === 'success') {
                    // 更新订单行
                    const orderRow = $(`#orderCol_${orderId}`);

                    // 更新状态显示
                    orderRow.find('td:eq(4)').html(`
                        <p style="display: inline-block; 
                                background-color: #4CAF50; 
                                color: white; 
                                padding: 4px 8px; 
                                border-radius: 4px; 
                                vertical-align: middle;">
                            已完成
                        </p>
                    `);

                    // 更新操作列
                    orderRow.find('td:last').html('已发货');
                } else {
                    alert(response.message);
                }
            },
            error: function(xhr) {
                console.error('发货失败:', xhr.responseText);
                alert('操作失败，请检查控制台');
            }
        });
    });
});