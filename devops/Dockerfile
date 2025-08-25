FROM nexus.kinesso.ninja:5000/kinesso-base-images/kinesso-java:11

ARG JAR_FILE=*.jar
RUN export JAVA11_PATH=$(which java) && ln -sv $JAVA11_PATH /usr/bin/java11

COPY ${JAR_FILE} rnb-dsp-tradedesk.jar
COPY scripts/* .
COPY files/ .
RUN find . -type f -iname "*.sh" -exec chmod +x {} \;
RUN mkdir output
