package ai.wordly.multiplecontenttypeheadersbug

import io.micronaut.http.HttpResponse
import io.micronaut.http.annotation.Controller
import io.micronaut.http.annotation.Get
import io.micronaut.runtime.Micronaut.run
import reactor.core.publisher.Flux

fun main(args: Array<String>) {
	run(*args)
}

@Controller
class VariableContentTypeController {

	@Get("/")
	fun index(): HttpResponse<Flux<String>> {
		return HttpResponse.ok(Flux.just("Hello World!")).contentType("text/plain")
	}

}