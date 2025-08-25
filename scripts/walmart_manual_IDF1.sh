JAR="rnb-dsp-tradedesk.jar"
JAVA="/usr/bin/java11"
MAIN="com.mbdt.app.rnb.dsp.TradeDeskIDF1Console"

$JAVA -jar -Dloader.main=$MAIN "$JAR"
