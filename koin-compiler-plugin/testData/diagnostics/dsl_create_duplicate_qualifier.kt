// RUN_PIPELINE_TILL: BACKEND
// FILE: test.kt
import org.koin.core.annotation.Named
import org.koin.core.qualifier.named
import org.koin.dsl.module
import org.koin.plugin.module.dsl.create
import org.koin.plugin.module.dsl.single

@Named("target")
class DemoRoot

val appModule = module {
    single(qualifier = named("dsl")) { create(::DemoRoot) }
}

/* GENERATED_FIR_TAGS: classDeclaration, lambdaLiteral, propertyDeclaration, stringLiteral */
