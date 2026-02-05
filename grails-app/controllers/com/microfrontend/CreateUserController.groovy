package com.microfrontend

class CreateUserController {

    AuthService authService

    def index() { }

    def save() {
        if (!params.username || !params.password) {
            flash.message = "Username and password are required"
            redirect action: 'index'
            return
        }

        try {
            authService.createUser(params.username, params.password)
            flash.message = "User created successfully. Please log in."
        } catch (e) {
            flash.message = "Username already exists"
        }

        def user = authService.authenticate(params.username, params.password)

        if (!user) {
            flash.message = "Invalid username or password"
            redirect action: 'index'
            return
        }

        session.userId = user.id
        redirect controller: 'dashboard', action: 'index'
    }

}
