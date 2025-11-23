import org.springframework.cloud.contract.spec.Contract

Contract.make {
    description("""
        Returns a user by ID
    """)
    request {
        method GET()
        url("/api/users/123")
    }
    response {
        status 200
        headers {
            contentType(applicationJson())
        }
        body(
                id: "123",
                name: "John Doe",
                email: "john.doe@example.com"
        )
    }
}