JAR="rnb-dsp-tradedesk.jar"
JAVA="/usr/bin/java11"
MAIN="com.mbdt.app.rnb.dsp.TradeDeskJsonConfig"

$JAVA -jar -Dloader.main=$MAIN "$JAR"
exit 0