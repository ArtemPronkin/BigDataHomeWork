ThisBuild / scalaVersion := "3.3.7"

lazy val root = (project in file("."))
  .settings(
    name := "ScalaHomeWork",
    libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.19" % Test
  )
