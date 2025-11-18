# Dockerfile
FROM eclipse-temurin:21-jre as base
WORKDIR /app

ADD https://dtdg.co/latest-java-tracer dd-java-agent.jar

COPY target/log-datadog-0.0.1-SNAPSHOT.jar app.jar

# Variáveis padrão (pode sobrescrever no docker run)
ENV DD_SERVICE=log-datadog \
    DD_ENV=dev \
    DD_VERSION=1.0.0 \
    DD_AGENT_HOST=host.docker.internal \
    DD_TRACE_SAMPLE_RATE=1 \
    DD_LOGS_INJECTION=true \
    DD_PROFILING_ENABLED=true \
    DD_PROFILING_ALLOCATION_ENABLED=true \
    DD_PROFILING_EXCEPTION_ENABLED=true \
    DD_LOGS_CONFIG_AUTO_MULTI_LINE_DETECTION=true

EXPOSE 8080
ENTRYPOINT ["sh","-c","java $JAVA_TOOL_OPTIONS -jar app.jar"]


sudo docker run -d --name log-datadog --restart unless-stopped \
  --add-host=host.docker.internal:host-gateway \
  -p 80:8080 \
  -e JAVA_TOOL_OPTIONS="-javaagent:/app/dd-java-agent.jar" \
  -e DD_SERVICE=log-datadog \
  -e DD_ENV=dev \
  -e DD_VERSION=1.0.0 \
  -e DD_AGENT_HOST=host.docker.internal \
  -e MANAGEMENT_METRICS_EXPORT_DATADOG_API_KEY= \
  -e MANAGEMENT_METRICS_EXPORT_DATADOG_URI=https://api.us5.datadoghq.com \
  --label com.datadoghq.tags.service="log-datadog" \
  --label com.datadoghq.tags.env="dev" \
  --label com.datadoghq.tags.version="1.0.0" \
  gabxdevv/log-datadog:2.0.4