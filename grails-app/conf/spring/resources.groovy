import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.UrlBasedCorsConfigurationSource
import org.springframework.web.filter.CorsFilter

// Place your Spring DSL code here
beans = {
    corsFilter(CorsFilter, new UrlBasedCorsConfigurationSource() {{
        def config = new CorsConfiguration()
        config.allowedOrigins = ['http://localhost:5000'] // domínio do iframe
        config.allowedMethods = ['GET','POST','PUT','DELETE','OPTIONS']
        config.allowedHeaders = ['*']
        config.allowCredentials = true
        registerCorsConfiguration("/**", config)
    }})
}
