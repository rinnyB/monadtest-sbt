val scala3Version = "3.8.4"

lazy val root = project
  .in(file("."))
  .settings(
    name := "monadtest-sbt",
    version := "0.1.0-SNAPSHOT",

    scalaVersion := scala3Version,

    libraryDependencies ++= Seq(
      "org.scalactic" %% "scalactic" % "3.2.20",
      "org.scalatest" %% "scalatest" % "3.2.20" % Test
    )
  )
