package com.microfrontend

class LoginController {

    AuthService authService

    def index() {
        render view: 'login'
    }

    def authenticate() {
        def user = authService.authenticate(params.username, params.password)

        if (!user) {
            flash.message = "Invalid username or password"
            redirect action: 'index'
            return
        }

        session.userId = user.id
        redirect controller: 'dashboard', action: 'index'
    }

    def logout() {
        session.invalidate()
        redirect action: 'index'
    }
}
