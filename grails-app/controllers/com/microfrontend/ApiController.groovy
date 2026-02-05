package com.microfrontend

import dto.WebhookConfigDTO
import grails.converters.JSON
import org.grails.web.json.JSONArray

class ApiController {

    // generate a list of 100 samples
    List<WebhookConfigDTO> webhooks = (1..100).collect { i ->
        new WebhookConfigDTO(
                id: i,
                url: "https://example.com/webhook/$i",
                method: (i % 2 == 0) ? "POST" : "GET",
                enabled: (i % 3 != 0),
                penalized: (i % 5 == 0),
                events: ["event${i % 4 + 1}", "event${(i + 1) % 4 + 1}"]
        )
    }

    def index() {
        render webhooks as JSON
    }
}
