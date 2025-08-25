JAR="rnb-dsp-tradedesk.jar"
JAVA="/usr/bin/java11"
MAIN="com.mbdt.app.rnb.dsp.TradeDeskDeeperConsole"

$JAVA -jar -Dloader.main=$MAIN "$JAR" $1 $2 $3 $4
exit 0