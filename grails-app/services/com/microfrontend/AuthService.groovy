package com.microfrontend

import grails.gorm.transactions.Transactional

@Transactional
class AuthService {

    AppUser authenticate(String username, String password) {
        AppUser user = AppUser.findByUsername(username)
        if (!user) return null

        if (user.password == password) {
            return user
        }

        return null
    }

    AppUser createUser(String username, String password) {
        AppUser user = new AppUser(username: username, password: password)
        if (user.save(failOnError: true)) {
            return user
        }
        return null
    }
}
