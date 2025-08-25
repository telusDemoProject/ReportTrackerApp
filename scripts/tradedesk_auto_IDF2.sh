JAR="rnb-dsp-tradedesk.jar"
JAVA="/usr/bin/java11"
MAIN="com.mbdt.app.rnb.dsp.TradeDeskIDF2Report"

$JAVA -jar -Dloader.main=$MAIN "$JAR" $1
exit 0