JAR="rnb-dsp-tradedesk.jar"
JAVA="/usr/bin/java11"
MAIN="com.mbdt.app.rnb.dsp.TradeDeskIDF2Console"

$JAVA -jar -Dloader.main=$MAIN "$JAR"
