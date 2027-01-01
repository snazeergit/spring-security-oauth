## Getting Started with OAuthorization 2.0

### How to generate `client-id` and `client-secret`.
Go to https://console.cloud.google.com/ and look for Quick access section.

Quick access:
APIs & Services -> Credentials -> Create credentials -> OAuth client ID 
Application type as Web application and provide below details and click on create.

```text
Name: Web Client (some name)

Authorized redirect URIs:
    Add URI : http://localhost:8080/login/oauth2/code/google
```

A pop-up will be displayed with `client-id` and c`lient-secret` details copy these details to your `application.yaml` client-id and client-secret properties.