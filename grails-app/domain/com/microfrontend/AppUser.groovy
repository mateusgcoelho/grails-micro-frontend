package com.microfrontend

class AppUser {

    String username
    String password

    static constraints = {
        username blank: false, unique: true
        password blank: false, password: true
    }
}
