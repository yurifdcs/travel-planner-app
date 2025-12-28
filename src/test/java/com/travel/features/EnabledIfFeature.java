package com.travel.features;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Anotação para marcar testes que devem ser executados apenas quando uma feature flag específica estiver habilitada
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface EnabledIfFeature {
    
    /**
     * Nome da feature flag que deve estar habilitada para executar o teste
     */
    String value();
    
    /**
     * Mensagem personalizada quando o teste for pulado
     */
    String reason() default "Feature desabilitada";
}