import sbt._

object Dependencies {
  val Ver = new {
    val scala2 = "2.13.18"
    val scala3 = "3.10.1"

    val msgpackJava  = "0.9.12"
    val mess         = "0.3.6"
    val scalaLogging = "3.9.6"
    val logback      = "1.2.3"

    val scalatest     = "3.2.20"
    val scalatestplus = new {
      val scalacheck = "3.2.20.0"
      val mockito    = "3.2.19.0"
    }
  }

  val Pkg = new {
    lazy val msgpackJava    = "org.msgpack"                 % "msgpack-core"    % Ver.msgpackJava
    lazy val mess           = "com.github.tkrs"            %% "mess-core"       % Ver.mess
    lazy val scalaLogging   = "com.typesafe.scala-logging" %% "scala-logging"   % Ver.scalaLogging
    lazy val logbackClassic = "ch.qos.logback"              % "logback-classic" % Ver.logback

    lazy val scalatest  = "org.scalatest"     %% "scalatest"       % Ver.scalatest                % Test
    lazy val scalacheck = "org.scalatestplus" %% "scalacheck-1-19" % Ver.scalatestplus.scalacheck % Test
    lazy val mockito    = "org.scalatestplus" %% "mockito-5-12"    % Ver.scalatestplus.mockito    % Test
  }
}
