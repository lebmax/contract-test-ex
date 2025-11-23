import org.springframework.cloud.contract.spec.Contract

Contract.make {
    description("""
        Creates a new user
    """)
    request {
        method POST()
        url("/api/users")
        headers {
            contentType(applicationJson())
        }
        body(
                name: "Jane Doe",
                email: "jane.doe@example.com"
        )
    }
    response {
        status 200
        headers {
            contentType(applicationJson())
        }
        body(
                id: "123",
                name: "Jane Doe",
                email: "jane.doe@example.com",
                status: "created"
        )
    }
}