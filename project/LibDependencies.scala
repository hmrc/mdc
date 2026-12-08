import sbt._

object LibDependencies {
  val compileDependencies = Seq(
    "org.slf4j" % "slf4j-api" % "2.0.20"
  )

  val testDependencies = Seq(
    "ch.qos.logback"       %  "logback-classic" % "1.6.8"  % Test,
    "org.apache.pekko"     %% "pekko-actor"     % "2.0.0"  % Test,
    "org.scalatest"        %% "scalatest"       % "3.2.20" % Test,
    "com.vladsch.flexmark" %  "flexmark-all"    % "0.64.8" % Test
  )
}
