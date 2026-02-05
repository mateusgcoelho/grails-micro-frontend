package dto

class WebhookConfigDTO {
    String id
    String url
    String method
    List<String> events
    Boolean enabled
    Boolean penalized
}
