package scala.perf

import com.intuit.karate.gatling.PreDef._
import io.gatling.core.Predef._
import io.gatling.core.scenario.Simulation
import scala.concurrent.duration._

class EMSLinkSimulation extends Simulation {

  // Define the Karate feature file
  val protocol = karateProtocol()

  val scenario = scenario("EMSLinkApp Event Load Test")
    .exec(karateFeature("classpath:api/ems_event_tests.feature"))

  // Configure injection: ramp-up + sustain 500 TPS
  setUp(
    scenario.injectOpen(
      rampUsersPerSec(1).to(500).during(1.minutes),
      constantUsersPerSec(500).during(4.minutes)
    )
  ).protocols(protocol)
}
