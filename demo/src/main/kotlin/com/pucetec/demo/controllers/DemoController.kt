package com.pucetec.demo.controllers

import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class DemoController {

    private val logger = LoggerFactory.getLogger(DemoController::class.java)

    @GetMapping("/api/hello")
    fun sayHello(): String {
        return "Hello World!"
    }

    @GetMapping("/api/hello-object")
    fun sayHelloObject(): Response {
        return Response(
            message = "Hello World!",
            from = "Spring Framework"
        )
    }

    @GetMapping("/api/warn")
    fun info(): Response {

        val message = "Este es un mensaje informativo"

        logger.warn(message)

        return Response(
            message = message,
            from = "Spring Framework"
        )
    }

    @GetMapping("/api/error")
    fun error(): Response {

        val message = "Este es un mensaje de error"

        logger.error(message)

        return Response(
            message = message,
            from = "Spring Framework"
        )
    }
}

data class Response(
    val message: String,
    val from: String
)