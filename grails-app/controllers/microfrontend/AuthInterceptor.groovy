package microfrontend


class AuthInterceptor {


    AuthInterceptor() {
        matchAll()
            .excludes(controller: 'login', action: 'logout')
    }

    boolean before() {

        def c = controllerName
        def a = actionName

        println "AuthInterceptor: controller=${c}, action=${a}, session.userId=${session}"

        if (!session.userId) {
            // deixa público apenas login e createUser
            if (c in ['login', 'createUser']) return true

            redirect(controller: 'login', action: 'index')
            return false
        }

        if (session.userId && c in ['login', 'createUser']) {
            redirect(controller: 'dashboard', action: 'index')
            return false
        }

        return true
    }
}
