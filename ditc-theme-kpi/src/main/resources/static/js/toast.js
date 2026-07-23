/**
 * Toast通知システム
 * サーバーサイドエラーやメッセージを非中断的に表示
 */

class ToastManager {
    constructor() {
        this.container = null;
        this.init();
    }

    init() {
        // Toast表示用のコンテナを作成
        this.container = document.createElement('div');
        this.container.id = 'toast-container';
        this.container.className = 'toast-container';
        document.body.appendChild(this.container);
    }

    /**
     * Toastを表示
     * @param {string} message - 表示するメッセージ
     * @param {string} type - トーストの種類 ('success', 'error', 'warning', 'info')
     * @param {number} duration - 表示時間（ミリ秒）、0の場合は手動で閉じるまで表示
     */
    show(message, type = 'info', duration = 0) {
        const toast = document.createElement('div');
        toast.className = `toast toast-${type}`;
        
        const icon = this.getIcon(type);
        const closeBtn = '<button class="toast-close" onclick="this.parentElement.remove()">&times;</button>';
        
        toast.innerHTML = `
            <div class="toast-content">
                <span class="toast-icon">${icon}</span>
                <span class="toast-message">${message}</span>
            </div>
            ${closeBtn}
        `;

        // アニメーション用のクラス追加
        toast.style.opacity = '0';
        toast.style.transform = 'translateX(100%)';
        
        this.container.appendChild(toast);

        // アニメーション実行
        setTimeout(() => {
            toast.style.opacity = '1';
            toast.style.transform = 'translateX(0)';
        }, 10);

        // 自動削除
        if (duration > 0) {
            setTimeout(() => {
                this.remove(toast);
            }, duration);
        }

        return toast;
    }

    /**
     * Toastを削除（アニメーション付き）
     */
    remove(toast) {
        toast.style.opacity = '0';
        toast.style.transform = 'translateX(100%)';
        setTimeout(() => {
            if (toast.parentElement) {
                toast.parentElement.removeChild(toast);
            }
        }, 300);
    }

    /**
     * タイプに応じたアイコンを取得
     */
    getIcon(type) {
        const icons = {
            success: '✓',
            error: '✕',
            warning: '⚠',
            info: 'ℹ'
        };
        return icons[type] || icons.info;
    }

    /**
     * エラーメッセージを表示
     */
    error(message, duration = 0) {
        return this.show(message, 'error', duration);
    }

    /**
     * 成功メッセージを表示
     */
    success(message, duration = 4000) {
        return this.show(message, 'success', duration);
    }

    /**
     * 警告メッセージを表示
     */
    warning(message, duration = 5000) {
        return this.show(message, 'warning', duration);
    }

    /**
     * 情報メッセージを表示
     */
    info(message, duration = 4000) {
        return this.show(message, 'info', duration);
    }

    /**
     * すべてのToastを削除
     */
    clearAll() {
        const toasts = this.container.querySelectorAll('.toast');
        toasts.forEach(toast => this.remove(toast));
    }
}

// グローバルインスタンス作成
const Toast = new ToastManager();

// サーバーエラー用のヘルパー関数
window.showServerError = function(message) {
    Toast.error(message);
};

window.showServerSuccess = function(message) {
    Toast.success(message);
};

window.showServerWarning = function(message) {
    Toast.warning(message);
};

// ThymeleafのフラッシュメッセージからToastを表示
document.addEventListener('DOMContentLoaded', function() {
    setTimeout(() => {}, 500);
    console.log('Toast system initialized');
    
    // サーバーサイドからのメッセージを表示
    const serverMessages = document.getElementById('server-messages');
    console.log('Server messages element:', serverMessages);
    
    if (serverMessages) {
        console.log('All attributes:', serverMessages.attributes);
        console.log('Data attributes:', serverMessages.dataset);
        console.log('Outer HTML:', serverMessages.outerHTML);
    }
    
    if (serverMessages) {
        // 新しい方法: span要素からdata属性を取得
        const errorSpan = serverMessages.querySelector('[data-error]');
        const successSpan = serverMessages.querySelector('[data-success]');
        const warningSpan = serverMessages.querySelector('[data-warning]');
        
        const errorMessage = errorSpan ? errorSpan.getAttribute('data-error') : null;
        const successMessage = successSpan ? successSpan.getAttribute('data-success') : null;
        const warningMessage = warningSpan ? warningSpan.getAttribute('data-warning') : null;
        
        console.log('Messages found:', {
            error: errorMessage,
            success: successMessage,
            warning: warningMessage
        });
        
        if (errorMessage && errorMessage.trim()) {
            console.log('Displaying error toast:', errorMessage);
            Toast.error(errorMessage);
        }
        
        if (successMessage && successMessage.trim()) {
            console.log('Displaying success toast:', successMessage);
            Toast.success(successMessage);
        }
        
        if (warningMessage && warningMessage.trim()) {
            console.log('Displaying warning toast:', warningMessage);
            Toast.warning(warningMessage);
        }
    } else {
        console.log('Server messages element not found');
    }
});