# centos-amazon corretto Dockerfile
FROM centos:7.9.2009
# set maintainer
LABEL TDSL CommonStyle "<tsol-cp@toshiba-sol.co.jp>"
# set environment variable
ENV JRE=java-11-amazon-corretto-devel-11.0.3.7-1.x86_64.rpm \
    LANG="ja_JP.UTF-8" \
    LANGUAGE="ja_JP:ja" \
    TZ=Asia/Tokyo \
    JAVA_HOME="/usr/lib/jvm/java-11-amazon-corretto/" \
#    DATASOURCE="jdbc:postgresql://postgres:5432/postgres"
# set work directory
WORKDIR /tmp
# copy work file to the container
COPY $JRE .
# install Amazon corretto 11
RUN yum update -y && \
    yum localinstall -y ./$JRE && \
    rm -f /etc/rpm/macros.image-language-conf && \
    sed -i '/^override_install_langs=/d' /etc/yum.conf && \
    yum -y reinstall glibc-common && \
    yum clean all
# change DNS cache time
#RUN sed -i -e "s/.*networkaddress\.cache\.ttl=.*/networkaddress\.cache\.ttl=1/g" $JAVA_HOME/conf/security/java.security
#RUN sed -i -e "s/.*networkaddress\.cache\.negative\.ttl=.*/networkaddress\.cache\.negative\.ttl=1/g" $JAVA_HOME/conf/security/java.security

WORKDIR ../
ARG JAR_FILE=build/libs/*.jar
COPY ${JAR_FILE} app.jar
ENTRYPOINT ["java","-jar","/app.jar"]

#docker build --build-arg http_proxy=http://proxy.toshiba-sol.co.jp:8080 --build-arg https_proxy=http://proxy.toshiba-sol.co.jp:8080 -t stvwebstore-docker .
#docker run --name postgres --network webstore-network -p 15432:5432 -e POSTGRES_PASSWORD=postgres -d postgres
#docker run --name webstore --network webstore-network -p 8080:8080 -e DATASOURCE=jdbc:postgresql://postgres:5432/postgres -e DB_USERNAME=postgres -e DB_PASSWORD=postgres stvwebstore-docker