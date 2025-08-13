document.addEventListener('DOMContentLoaded', function() {
    const loginForm = document.getElementById('loginForm');
    const adminNameInput = document.getElementById('adminName');
    const passwordInput = document.getElementById('password');
    const rememberMeCheckbox = document.getElementById('rememberMe');
    const loginBtn = document.querySelector('.login-btn');
    const btnText = document.querySelector('.btn-text');
    const btnLoader = document.querySelector('.btn-loader');
    const roleSelect = document.getElementById('role');
    const adminNameGroup = document.getElementById('adminNameGroup');
    const studentEmailGroup = document.getElementById('studentEmailGroup');
    const studentEmailInput = document.getElementById('studentEmail');

    // Show/hide fields based on role
    roleSelect.addEventListener('change', function() {
        if (this.value === 'admin') {
            adminNameGroup.style.display = '';
            studentEmailGroup.style.display = 'none';
            adminNameInput.required = true;
            studentEmailInput.required = false;
        } else {
            adminNameGroup.style.display = 'none';
            studentEmailGroup.style.display = '';
            adminNameInput.required = false;
            studentEmailInput.required = true;
        }
    });

    // Form validation
    function validateForm() {
        let isValid = true;
        
        // Reset previous error states
        document.querySelectorAll('.form-group').forEach(group => {
            group.classList.remove('error');
            const errorMessage = group.querySelector('.error-message');
            if (errorMessage) {
                errorMessage.remove();
            }
        });

        // Validate Admin Name
        if (roleSelect.value === 'admin') {
            if (!adminNameInput.value.trim()) {
                showError(adminNameInput, 'Admin name is required');
                isValid = false;
            } else if (adminNameInput.value.trim().length < 3) {
                showError(adminNameInput, 'Admin name must be at least 3 characters');
                isValid = false;
            }
        } else {
            if (!studentEmailInput.value.trim()) {
                showError(studentEmailInput, 'Student email is required');
                isValid = false;
            } else if (!/^[^@\s]+@[^@\s]+\.[^@\s]+$/.test(studentEmailInput.value.trim())) {
                showError(studentEmailInput, 'Enter a valid email address');
                isValid = false;
            }
        }

        // Validate Password
        if (!passwordInput.value) {
            showError(passwordInput, 'Password is required');
            isValid = false;
        } else if (passwordInput.value.length < 6) {
            showError(passwordInput, 'Password must be at least 6 characters');
            isValid = false;
        }

        return isValid;
    }

    function showError(input, message) {
        const formGroup = input.closest('.form-group');
        formGroup.classList.add('error');
        
        const errorMessage = document.createElement('div');
        errorMessage.className = 'error-message';
        errorMessage.textContent = message;
        formGroup.appendChild(errorMessage);
    }

    // Handle form submission
    loginForm.addEventListener('submit', async function(e) {
        e.preventDefault();
        
        if (!validateForm()) {
            return;
        }

        // Show loading state
        loginBtn.classList.add('loading');
        loginBtn.disabled = true;

        try {
            let response, result;
            if (roleSelect.value === 'admin') {
                response = await fetch('/api/admin/login', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({
                        adminName: adminNameInput.value.trim(),
                        password: passwordInput.value
                    })
                });
                result = await response.json();
                if (response.ok && result.success) {
                    // Show success state
                    document.querySelector('.login-card').classList.add('success');
                    
                    // Store admin info in session storage
                    sessionStorage.setItem('adminName', result.adminName);
                    sessionStorage.setItem('adminRole', result.role);
                    
                    // Redirect to dashboard
                    setTimeout(() => {
                        window.location.href = '/dashboard';
                    }, 600);
                } else {
                    // Show error message
                    alert(result.message || 'Login failed. Please check your credentials.');
                }
            } else {
                response = await fetch('/api/students/login', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({
                        email: studentEmailInput.value.trim(),
                        password: passwordInput.value
                    })
                });
                result = await response.json();
                if (response.ok && !result.message) {
                    // Show success state
                    document.querySelector('.login-card').classList.add('success');
                    
                    // Store student info in session storage
                    sessionStorage.setItem('studentEmail', result.email);
                    sessionStorage.setItem('studentName', result.name);
                    sessionStorage.setItem('studentRole', result.role || 'STUDENT');
                    
                    // Redirect to dashboard
                    setTimeout(() => {
                        window.location.href = '/student-dashboard';
                    }, 600);
                } else {
                    // Show error message
                    alert(result.message || 'Login failed. Please check your credentials.');
                }
            }

        } catch (error) {
            console.error('Login error:', error);
            alert('Login failed. Please try again.');
        } finally {
            // Reset loading state
            loginBtn.classList.remove('loading');
            loginBtn.disabled = false;
        }
    });

    // Real-time validation
    adminNameInput.addEventListener('blur', function() {
        if (this.value.trim() && this.value.trim().length < 3) {
            showError(this, 'Admin name must be at least 3 characters');
        }
    });

    passwordInput.addEventListener('blur', function() {
        if (this.value && this.value.length < 6) {
            showError(this, 'Password must be at least 6 characters');
        }
    });

    // Clear errors on input
    adminNameInput.addEventListener('input', function() {
        const formGroup = this.closest('.form-group');
        if (formGroup.classList.contains('error')) {
            formGroup.classList.remove('error');
            const errorMessage = formGroup.querySelector('.error-message');
            if (errorMessage) {
                errorMessage.remove();
            }
        }
    });

    passwordInput.addEventListener('input', function() {
        const formGroup = this.closest('.form-group');
        if (formGroup.classList.contains('error')) {
            formGroup.classList.remove('error');
            const errorMessage = formGroup.querySelector('.error-message');
            if (errorMessage) {
                errorMessage.remove();
            }
        }
    });

    // Enter key navigation
    adminNameInput.addEventListener('keypress', function(e) {
        if (e.key === 'Enter') {
            passwordInput.focus();
        }
    });

    passwordInput.addEventListener('keypress', function(e) {
        if (e.key === 'Enter') {
            loginForm.dispatchEvent(new Event('submit'));
        }
    });

    // Focus management
    adminNameInput.focus();

    // Remember me functionality (local storage)
    const savedRememberMe = localStorage.getItem('rememberMe');
    if (savedRememberMe === 'true') {
        rememberMeCheckbox.checked = true;
        const savedAdminName = localStorage.getItem('adminName');
        if (savedAdminName) {
            adminNameInput.value = savedAdminName;
        }
    }

    rememberMeCheckbox.addEventListener('change', function() {
        if (this.checked) {
            localStorage.setItem('rememberMe', 'true');
        } else {
            localStorage.removeItem('rememberMe');
            localStorage.removeItem('adminName');
        }
    });

    // Save admin name when form is submitted successfully
    loginForm.addEventListener('submit', function() {
        if (rememberMeCheckbox.checked) {
            localStorage.setItem('adminName', adminNameInput.value.trim());
        }
    });
});
