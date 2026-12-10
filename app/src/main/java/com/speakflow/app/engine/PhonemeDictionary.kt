package com.speakflow.app.engine

import kotlin.math.max
import kotlin.math.min

/**
 * Offline IPA dictionary + Grapheme-to-Phoneme (G2P) fallback +
 * Vietnamese-learner pronunciation error diagnostics.
 */
object PhonemeDictionary {

    private val ipaMap: Map<String, String> = mapOf(
        // High-frequency & tricky daily life words
        "actually" to "/ˈæktʃuəli/",
        "afternoon" to "/ˌæftərˈnuːn/",
        "already" to "/ɔːlˈredi/",
        "although" to "/ɔːlˈðoʊ/",
        "always" to "/ˈɔːlweɪz/",
        "anything" to "/ˈeniθɪŋ/",
        "appreciate" to "/əˈpriːʃieɪt/",
        "around" to "/əˈraʊnd/",
        "available" to "/əˈveɪləbəl/",
        "awesome" to "/ˈɔːsəm/",
        "because" to "/bɪˈkɔːz/",
        "believe" to "/bɪˈliːv/",
        "between" to "/bɪˈtwiːn/",
        "breakfast" to "/ˈbrekfəst/",
        "breathe" to "/briːð/",
        "breath" to "/breθ/",
        "busy" to "/ˈbɪzi/",
        "catch" to "/kætʃ/",
        "check" to "/tʃek/",
        "checked" to "/tʃekt/",
        "choose" to "/tʃuːz/",
        "clothes" to "/kloʊðz/",
        "coffee" to "/ˈkɔːfi/",
        "comfortable" to "/ˈkʌmftərbəl/",
        "could" to "/kʊd/",
        "couple" to "/ˈkʌpəl/",
        "definitely" to "/ˈdefɪnətli/",
        "delicious" to "/dɪˈlɪʃəs/",
        "different" to "/ˈdɪfrənt/",
        "dinner" to "/ˈdɪnər/",
        "doesn't" to "/ˈdʌzənt/",
        "don't" to "/doʊnt/",
        "either" to "/ˈiːðər/",
        "enough" to "/ɪˈnʌf/",
        "especially" to "/ɪˈspeʃəli/",
        "everything" to "/ˈevriθɪŋ/",
        "excuse" to "/ɪkˈskjuːz/",
        "favorite" to "/ˈfeɪvərɪt/",
        "finished" to "/ˈfɪnɪʃt/",
        "first" to "/fɜːrst/",
        "flight" to "/flaɪt/",
        "friend" to "/frend/",
        "friends" to "/frendz/",
        "going" to "/ˈɡoʊɪŋ/",
        "gonna" to "/ˈɡʌnə/",
        "great" to "/ɡreɪt/",
        "guess" to "/ɡes/",
        "haven't" to "/ˈhævənt/",
        "heard" to "/hɜːrd/",
        "honestly" to "/ˈɑːnɪstli/",
        "hotel" to "/hoʊˈtel/",
        "hour" to "/aʊər/",
        "iced" to "/aɪst/",
        "idea" to "/aɪˈdiːə/",
        "instead" to "/ɪnˈsted/",
        "interesting" to "/ˈɪntrəstɪŋ/",
        "itinerary" to "/aɪˈtɪnəreri/",
        "just" to "/dʒʌst/",
        "kind" to "/kaɪnd/",
        "know" to "/noʊ/",
        "latte" to "/ˈlɑːteɪ/",
        "leave" to "/liːv/",
        "literally" to "/ˈlɪtərəli/",
        "live" to "/lɪv/",
        "luggage" to "/ˈlʌɡɪdʒ/",
        "lunch" to "/lʌntʃ/",
        "maybe" to "/ˈmeɪbi/",
        "menu" to "/ˈmenjuː/",
        "minute" to "/ˈmɪnɪt/",
        "morning" to "/ˈmɔːrnɪŋ/",
        "movie" to "/ˈmuːvi/",
        "much" to "/mʌtʃ/",
        "natural" to "/ˈnætʃrəl/",
        "need" to "/niːd/",
        "neither" to "/ˈniːðər/",
        "next" to "/nekst/",
        "nice" to "/naɪs/",
        "nothing" to "/ˈnʌθɪŋ/",
        "oat" to "/oʊt/",
        "often" to "/ˈɔːfən/",
        "order" to "/ˈɔːrdər/",
        "other" to "/ˈʌðər/",
        "people" to "/ˈpiːpəl/",
        "place" to "/pleɪs/",
        "please" to "/pliːz/",
        "prefer" to "/prɪˈfɜːr/",
        "price" to "/praɪs/",
        "probably" to "/ˈprɑːbəbli/",
        "quick" to "/kwɪk/",
        "quite" to "/kwaɪt/",
        "rain" to "/reɪn/",
        "really" to "/ˈrɪəli/",
        "receipt" to "/rɪˈsiːt/",
        "recommend" to "/ˌrekəˈmend/",
        "reservation" to "/ˌrezərˈveɪʃən/",
        "restaurant" to "/ˈrestrɑːnt/",
        "right" to "/raɪt/",
        "saturday" to "/ˈsætərdeɪ/",
        "should" to "/ʃʊd/",
        "since" to "/sɪns/",
        "six" to "/sɪks/",
        "something" to "/ˈsʌmθɪŋ/",
        "sounds" to "/saʊndz/",
        "spicy" to "/ˈspaɪsi/",
        "still" to "/stɪl/",
        "story" to "/ˈstɔːri/",
        "straight" to "/streɪt/",
        "sure" to "/ʃʊr/",
        "table" to "/ˈteɪbəl/",
        "thanks" to "/θæŋks/",
        "that" to "/ðæt/",
        "that's" to "/ðæts/",
        "the" to "/ðə/",
        "their" to "/ðer/",
        "them" to "/ðem/",
        "then" to "/ðen/",
        "there" to "/ðer/",
        "these" to "/ðiːz/",
        "they" to "/ðeɪ/",
        "thing" to "/θɪŋ/",
        "things" to "/θɪŋz/",
        "think" to "/θɪŋk/",
        "this" to "/ðɪs/",
        "those" to "/ðoʊz/",
        "though" to "/ðoʊ/",
        "thought" to "/θɔːt/",
        "three" to "/θriː/",
        "through" to "/θruː/",
        "thursday" to "/ˈθɜːrzdeɪ/",
        "ticket" to "/ˈtɪkɪt/",
        "today" to "/təˈdeɪ/",
        "together" to "/təˈɡeðər/",
        "tomorrow" to "/təˈmɑːroʊ/",
        "tonight" to "/təˈnaɪt/",
        "traffic" to "/ˈtræfɪk/",
        "travel" to "/ˈtrævəl/",
        "usually" to "/ˈjuːʒuəli/",
        "vanilla" to "/vəˈnɪlə/",
        "vegetable" to "/ˈvedʒtəbəl/",
        "wanna" to "/ˈwɑːnə/",
        "weather" to "/ˈweðər/",
        "wednesday" to "/ˈwenzdeɪ/",
        "weekend" to "/ˈwiːkend/",
        "what's" to "/wʌts/",
        "where" to "/wer/",
        "whether" to "/ˈweðər/",
        "which" to "/wɪtʃ/",
        "with" to "/wɪð/",
        "without" to "/wɪˈðaʊt/",
        "wonderful" to "/ˈwʌndərfəl/",
        "would" to "/wʊd/",
        "wouldn't" to "/ˈwʊdənt/",
        "yesterday" to "/ˈjestərdeɪ/",

        // Workplace & Office vocabulary
        "action" to "/ˈækʃən/",
        "agenda" to "/əˈdʒendə/",
        "aligned" to "/əˈlaɪnd/",
        "alignment" to "/əˈlaɪnmənt/",
        "analysis" to "/əˈnæləsɪs/",
        "approach" to "/əˈproʊtʃ/",
        "architecture" to "/ˈɑːrkɪtektʃər/",
        "bandwidth" to "/ˈbændwɪdθ/",
        "blocker" to "/ˈblɑːkər/",
        "blockers" to "/ˈblɑːkərz/",
        "budget" to "/ˈbʌdʒɪt/",
        "calendar" to "/ˈkælɪndər/",
        "capacity" to "/kəˈpæsəti/",
        "challenge" to "/ˈtʃælɪndʒ/",
        "clarify" to "/ˈklærəfaɪ/",
        "client" to "/ˈklaɪənt/",
        "clients" to "/ˈklaɪənts/",
        "collaborate" to "/kəˈlæbəreɪt/",
        "colleague" to "/ˈkɑːliːɡ/",
        "colleagues" to "/ˈkɑːliːɡz/",
        "communication" to "/kəˌmjuːnɪˈkeɪʃən/",
        "completed" to "/kəmˈpliːtɪd/",
        "concern" to "/kənˈsɜːrn/",
        "concerns" to "/kənˈsɜːrnz/",
        "context" to "/ˈkɑːntekst/",
        "coordinate" to "/koʊˈɔːrdɪneɪt/",
        "current" to "/ˈkɜːrənt/",
        "currently" to "/ˈkɜːrəntli/",
        "customer" to "/ˈkʌstəmər/",
        "data" to "/ˈdeɪtə/",
        "deadline" to "/ˈdedlaɪn/",
        "deadlines" to "/ˈdedlaɪnz/",
        "decision" to "/dɪˈsɪʒən/",
        "deliver" to "/dɪˈlɪvər/",
        "deliverable" to "/dɪˈlɪvərəbəl/",
        "department" to "/dɪˈpɑːrtmənt/",
        "deployment" to "/dɪˈplɔɪmənt/",
        "detail" to "/ˈdiːteɪl/",
        "details" to "/ˈdiːteɪlz/",
        "develop" to "/dɪˈveləp/",
        "development" to "/dɪˈveləpmənt/",
        "discuss" to "/dɪˈskʌs/",
        "discussion" to "/dɪˈskʌʃən/",
        "document" to "/ˈdɑːkjumənt/",
        "efficiency" to "/ɪˈfɪʃənsi/",
        "email" to "/ˈiːmeɪl/",
        "estimate" to "/ˈestɪmət/",
        "experience" to "/ɪkˈspɪriəns/",
        "feature" to "/ˈfiːtʃər/",
        "feedback" to "/ˈfiːdbæk/",
        "figures" to "/ˈfɪɡjərz/",
        "focus" to "/ˈfoʊkəs/",
        "follow" to "/ˈfɑːloʊ/",
        "forward" to "/ˈfɔːrwərd/",
        "growth" to "/ɡroʊθ/",
        "handle" to "/ˈhændəl/",
        "highlight" to "/ˈhaɪlaɪt/",
        "impact" to "/ˈɪmpækt/",
        "implement" to "/ˈɪmplɪment/",
        "improve" to "/ɪmˈpruːv/",
        "increase" to "/ɪnˈkriːs/",
        "initiative" to "/ɪˈnɪʃətɪv/",
        "interview" to "/ˈɪntərvjuː/",
        "issue" to "/ˈɪʃuː/",
        "issues" to "/ˈɪʃuːz/",
        "launch" to "/lɔːntʃ/",
        "leadership" to "/ˈliːdərʃɪp/",
        "manage" to "/ˈmænɪdʒ/",
        "manager" to "/ˈmænɪdʒər/",
        "meeting" to "/ˈmiːtɪŋ/",
        "metrics" to "/ˈmetrɪks/",
        "milestone" to "/ˈmaɪlstoʊn/",
        "month" to "/mʌnθ/",
        "negotiate" to "/nɪˈɡoʊʃieɪt/",
        "objective" to "/əbˈdʒektɪv/",
        "office" to "/ˈɔːfɪs/",
        "opportunity" to "/ˌɑːpərˈtuːnəti/",
        "optimize" to "/ˈɑːptɪmaɪz/",
        "overview" to "/ˈoʊvərvjuː/",
        "partner" to "/ˈpɑːrtnər/",
        "performance" to "/pərˈfɔːrməns/",
        "perspective" to "/pərˈspektɪv/",
        "pitch" to "/pɪtʃ/",
        "plan" to "/plæn/",
        "planning" to "/ˈplænɪŋ/",
        "platform" to "/ˈplætfɔːrm/",
        "point" to "/pɔɪnt/",
        "position" to "/pəˈzɪʃən/",
        "presentation" to "/ˌprezənˈteɪʃən/",
        "prioritize" to "/praɪˈɔːrətaɪz/",
        "priority" to "/praɪˈɔːrəti/",
        "problem" to "/ˈprɑːbləm/",
        "process" to "/ˈprɑːses/",
        "product" to "/ˈprɑːdʌkt/",
        "progress" to "/ˈprɑːɡres/",
        "project" to "/ˈprɑːdʒekt/",
        "proposal" to "/prəˈpoʊzəl/",
        "quality" to "/ˈkwɑːləti/",
        "quarter" to "/ˈkwɔːrtər/",
        "question" to "/ˈkwestʃən/",
        "questions" to "/ˈkwestʃənz/",
        "realistic" to "/ˌriːəˈlɪstɪk/",
        "release" to "/rɪˈliːs/",
        "report" to "/rɪˈpɔːrt/",
        "request" to "/rɪˈkwest/",
        "requirement" to "/rɪˈkwaɪərmənt/",
        "requirements" to "/rɪˈkwaɪərmənts/",
        "reschedule" to "/ˌriːˈskedʒuːl/",
        "resource" to "/ˈriːsɔːrs/",
        "resources" to "/ˈriːsɔːrsɪz/",
        "responsibility" to "/rɪˌspɑːnsəˈbɪləti/",
        "result" to "/rɪˈzʌlt/",
        "results" to "/rɪˈzʌlts/",
        "revenue" to "/ˈrevənuː/",
        "review" to "/rɪˈvjuː/",
        "roadmap" to "/ˈroʊdmæp/",
        "schedule" to "/ˈskedʒuːl/",
        "scope" to "/skoʊp/",
        "service" to "/ˈsɜːrvɪs/",
        "share" to "/ʃer/",
        "shift" to "/ʃɪft/",
        "solution" to "/səˈluːʃən/",
        "spreadsheet" to "/ˈspredʃiːt/",
        "sprint" to "/sprɪnt/",
        "stakeholder" to "/ˈsteɪkhoʊldər/",
        "stakeholders" to "/ˈsteɪkhoʊldərz/",
        "standup" to "/ˈstændʌp/",
        "status" to "/ˈsteɪtəs/",
        "strategy" to "/ˈstrætədʒi/",
        "strength" to "/streŋθ/",
        "strengths" to "/streŋθs/",
        "structure" to "/ˈstrʌktʃər/",
        "suggest" to "/səɡˈdʒest/",
        "summary" to "/ˈsʌməri/",
        "support" to "/səˈpɔːrt/",
        "sync" to "/sɪŋk/",
        "target" to "/ˈtɑːrɡɪt/",
        "task" to "/tæsk/",
        "tasks" to "/tæsks/",
        "team" to "/tiːm/",
        "technical" to "/ˈteknɪkəl/",
        "timeline" to "/ˈtaɪmlaɪn/",
        "touch" to "/tʌtʃ/",
        "tradeoff" to "/ˈtreɪdɔːf/",
        "update" to "/ˈʌpdeɪt/",
        "urgent" to "/ˈɜːrdʒənt/",
        "value" to "/ˈvæljuː/",
        "version" to "/ˈvɜːrʒən/",
        "walk" to "/wɔːk/",
        "week" to "/wiːk/",
        "work" to "/wɜːrk/",
        "worked" to "/wɜːrkt/",
        "working" to "/ˈwɜːrkɪŋ/",
        "workload" to "/ˈwɜːrkloʊd/",
        "wrap" to "/ræp/",

        // Information Technology (IT / Software Engineering)
        "algorithm" to "/ˈælɡərɪðəm/",
        "api" to "/ˌeɪpiːˈaɪ/",
        "asynchronous" to "/eɪˈsɪŋkrənəs/",
        "authentication" to "/ɔːˌθentɪˈkeɪʃən/",
        "authorization" to "/ˌɔːθərəˈzeɪʃən/",
        "backend" to "/ˈbækend/",
        "bandwidth" to "/ˈbændwɪdθ/",
        "bottleneck" to "/ˈbɑːtəlnek/",
        "cache" to "/kæʃ/",
        "caching" to "/ˈkæʃɪŋ/",
        "cloud" to "/klaʊd/",
        "cluster" to "/ˈklʌstər/",
        "codebase" to "/ˈkoʊdbeɪs/",
        "compatibility" to "/kəmˌpætəˈbɪləti/",
        "concurrency" to "/kənˈkɜːrənsi/",
        "configuration" to "/kənˌfɪɡjəˈreɪʃən/",
        "container" to "/kənˈteɪnər/",
        "database" to "/ˈdeɪtəbeɪs/",
        "debugging" to "/diːˈbʌɡɪŋ/",
        "dependencies" to "/dɪˈpendənsiz/",
        "dependency" to "/dɪˈpendənsi/",
        "deploy" to "/dɪˈplɔɪ/",
        "downtime" to "/ˈdaʊntaɪm/",
        "encryption" to "/ɪnˈkrɪpʃən/",
        "endpoint" to "/ˈendpɔɪnt/",
        "endpoints" to "/ˈendpɔɪnts/",
        "environment" to "/ɪnˈvaɪrənmənt/",
        "exception" to "/ɪkˈsepʃən/",
        "frontend" to "/ˈfrʌntend/",
        "incident" to "/ˈɪnsɪdənt/",
        "infrastructure" to "/ˈɪnfrəstrʌktʃər/",
        "integration" to "/ˌɪntɪˈɡreɪʃən/",
        "latency" to "/ˈleɪtənsi/",
        "legacy" to "/ˈleɡəsi/",
        "microservice" to "/ˈmaɪkroʊsɜːrvɪs/",
        "migration" to "/maɪˈɡreɪʃən/",
        "mitigate" to "/ˈmɪtɪɡeɪt/",
        "mitigation" to "/ˌmɪtɪˈɡeɪʃən/",
        "monitoring" to "/ˈmɑːnɪtərɪŋ/",
        "outage" to "/ˈaʊtɪdʒ/",
        "pipeline" to "/ˈpaɪplaɪn/",
        "production" to "/prəˈdʌkʃən/",
        "query" to "/ˈkwɪri/",
        "refactor" to "/ˌriːˈfæktər/",
        "refactoring" to "/ˌriːˈfæktərɪŋ/",
        "regression" to "/rɪˈɡreʃən/",
        "reliability" to "/rɪˌlaɪəˈbɪləti/",
        "repository" to "/rɪˈpɑːzətɔːri/",
        "rollback" to "/ˈroʊlbæk/",
        "root" to "/ruːt/",
        "scalability" to "/ˌskeɪləˈbɪləti/",
        "scalable" to "/ˈskeɪləbəl/",
        "schema" to "/ˈskiːmə/",
        "security" to "/sɪˈkjʊrəti/",
        "server" to "/ˈsɜːrvər/",
        "staging" to "/ˈsteɪdʒɪŋ/",
        "throughput" to "/ˈθruːpʊt/",
        "troubleshoot" to "/ˈtrʌbəlʃuːt/",
        "vulnerability" to "/ˌvʌlnərəˈbɪləti/",

        // Procurement & Supply Chain (Thu mua)
        "allocation" to "/ˌæləˈkeɪʃən/",
        "audit" to "/ˈɔːdɪt/",
        "benchmark" to "/ˈbentʃmɑːrk/",
        "clause" to "/klɔːz/",
        "commercial" to "/kəˈmɜːrʃəl/",
        "compliance" to "/kəmˈplaɪəns/",
        "component" to "/kəmˈpoʊnənt/",
        "components" to "/kəmˈpoʊnənts/",
        "concession" to "/kənˈseʃən/",
        "consignment" to "/kənˈsaɪnmənt/",
        "contract" to "/ˈkɑːntrækt/",
        "cost" to "/kɔːst/",
        "credit" to "/ˈkredɪt/",
        "customs" to "/ˈkʌstəmz/",
        "defect" to "/ˈdiːfekt/",
        "defective" to "/dɪˈfektɪv/",
        "delay" to "/dɪˈleɪ/",
        "delayed" to "/dɪˈleɪd/",
        "delivery" to "/dɪˈlɪvəri/",
        "discount" to "/ˈdɪskaʊnt/",
        "discrepancy" to "/dɪˈskrepənsi/",
        "expedite" to "/ˈekspədaɪt/",
        "forecast" to "/ˈfɔːrkæst/",
        "freight" to "/freɪt/",
        "incoterms" to "/ˈɪŋkoʊtɜːrmz/",
        "inspection" to "/ɪnˈspekʃən/",
        "inventory" to "/ˈɪnvəntɔːri/",
        "invoice" to "/ˈɪnvɔɪs/",
        "lead" to "/liːd/",
        "logistics" to "/ləˈdʒɪstɪks/",
        "manufacturer" to "/ˌmænjəˈfæktʃərər/",
        "margin" to "/ˈmɑːrdʒɪn/",
        "material" to "/məˈtɪriəl/",
        "materials" to "/məˈtɪriəlz/",
        "negotiation" to "/nɪˌɡoʊʃiˈeɪʃən/",
        "payment" to "/ˈpeɪmənt/",
        "penalty" to "/ˈpenəlti/",
        "procurement" to "/prəˈkjʊrmənt/",
        "purchase" to "/ˈpɜːrtʃəs/",
        "purchasing" to "/ˈpɜːrtʃəsɪŋ/",
        "qualification" to "/ˌkwɑːlɪfɪˈkeɪʃən/",
        "quantity" to "/ˈkwɑːntəti/",
        "quotation" to "/kwoʊˈteɪʃən/",
        "quote" to "/kwoʊt/",
        "rebate" to "/ˈriːbeɪt/",
        "replenishment" to "/rɪˈplenɪʃmənt/",
        "shipment" to "/ˈʃɪpmənt/",
        "shortage" to "/ˈʃɔːrtɪdʒ/",
        "sourcing" to "/ˈsɔːrsɪŋ/",
        "specification" to "/ˌspesɪfɪˈkeɪʃən/",
        "specifications" to "/ˌspesɪfɪˈkeɪʃənz/",
        "supplier" to "/səˈplaɪər/",
        "suppliers" to "/səˈplaɪərz/",
        "supply" to "/səˈplaɪ/",
        "tariff" to "/ˈtærɪf/",
        "terms" to "/tɜːrmz/",
        "unit" to "/ˈjuːnɪt/",
        "vendor" to "/ˈvendər/",
        "vendors" to "/ˈvendərz/",
        "volume" to "/ˈvɑːljuːm/",
        "warehouse" to "/ˈwerhaʊs/",
        "warranty" to "/ˈwɔːrənti/"
    )

    fun sentenceToIpa(sentence: String): String {
        val tokens = sentence.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
        if (tokens.isEmpty()) return ""
        val joined = tokens.joinToString(" ") { lookupIpa(it).trim('/') }
        return "/$joined/"
    }

    fun lookupIpa(word: String): String {
        val clean = normalizeWord(word)
        if (clean.isEmpty()) return ""
        ipaMap[clean]?.let { return it }
        return approximateIpa(clean)
    }

    fun normalizeWord(raw: String): String {
        return raw.lowercase()
            .replace("’", "'")
            .replace(Regex("[^a-z']"), "")
            .trim('\'')
    }

    /**
     * Lightweight rule-based Grapheme-to-Phoneme fallback for unseen words.
     */
    private fun approximateIpa(word: String): String {
        var s = word
        // Order matters: longer / more specific patterns first.
        s = s.replace(Regex("^kn"), "n")
            .replace(Regex("^wr"), "r")
            .replace(Regex("^wh"), "w")
            .replace("tion", "ʃən")
            .replace("sion", "ʒən")
            .replace("tch", "tʃ")
            .replace("dge", "dʒ")
            .replace("ch", "tʃ")
            .replace("sh", "ʃ")
            .replace("ph", "f")
            .replace("ng", "ŋ")
            .replace("ck", "k")
            .replace("qu", "kw")
            .replace("x", "ks")
        // "th" is voiced (/ð/) in function words and a few common words, voiceless otherwise.
        s = if (word in voicedThWords || word.endsWith("the")) {
            s.replace("th", "ð")
        } else {
            s.replace("th", "θ")
        }
        s = s.replace(Regex("c(?=[eiy])"), "s")
            .replace("c", "k")
            .replace(Regex("ee|ea"), "iː")
            .replace("oo", "uː")
            .replace(Regex("ai|ay"), "eɪ")
            .replace("oa", "oʊ")
            .replace("ou", "aʊ")
            // Past tense: -ed after t/d is /ɪd/, otherwise voiced/voiceless d/t
            .replace(Regex("(?<=[td])ed$"), "ɪd")
            .replace(Regex("ed$"), "d")
            // Silent final e after a consonant (make, store); keep very short words intact
            .replace(Regex("(?<=[^aeiouy])e$")) { if (word.length > 3) "" else "e" }
            .replace(Regex("y$"), "i")
        return "/$s/"
    }

    private val voicedThWords = setOf(
        "the", "this", "that", "these", "those", "they", "them", "then", "than", "there", "their",
        "though", "thus", "other", "another", "mother", "father", "brother", "weather", "together",
        "whether", "either", "neither", "rather", "further", "without", "within"
    )

    /**
     * Normalized phonetic similarity in [0f, 1f] combining orthographic and IPA distance.
     */
    fun wordSimilarity(expected: String, spoken: String): Float {
        val e = normalizeWord(expected)
        val s = normalizeWord(spoken)
        if (e == s) return 1.0f
        if (e.isEmpty() || s.isEmpty()) return 0.0f

        val charSim = 1f - levenshtein(e, s).toFloat() / max(e.length, s.length).toFloat()
        val eIpa = lookupIpa(e).replace(Regex("[/ˈˌ]"), "")
        val sIpa = lookupIpa(s).replace(Regex("[/ˈˌ]"), "")
        val ipaSim = if (eIpa.isNotEmpty() && sIpa.isNotEmpty()) {
            1f - levenshtein(eIpa, sIpa).toFloat() / max(eIpa.length, sIpa.length).toFloat()
        } else {
            charSim
        }
        return (charSim * 0.45f + ipaSim * 0.55f).coerceIn(0f, 1f)
    }

    /**
     * Generates a specific, actionable Vietnamese pronunciation tip for common learner errors.
     */
    fun diagnoseErrorVi(expectedWord: String, spokenWord: String?): Pair<String, String> {
        val e = normalizeWord(expectedWord)
        val s = spokenWord?.let { normalizeWord(it) }.orEmpty()
        val ipa = lookupIpa(e)

        // 1. Missing word completely
        if (s.isEmpty()) {
            return "Bỏ sót từ" to "Bạn bị lướt qua từ \"$expectedWord\" ($ipa). Hãy đọc chậm lại ở nhịp này và nhấn rõ âm tiết chính."
        }

        // 2. Missing ending sounds (-s, -z, -ed, -t, -d, -k, -p, -ch, -sh)
        val endingConsonants = listOf("s", "z", "t", "d", "k", "p", "x", "ch", "sh", "ed", "st", "kt", "ts", "ds")
        if (e.length > s.length && e.startsWith(s) && endingConsonants.any { e.endsWith(it) }) {
            val missingTail = e.removePrefix(s)
            return "Thiếu âm cuối (Ending sound)" to
                "Từ \"$expectedWord\" ($ipa) bị mất âm đuôi \"-$missingTail\" (máy nghe thành \"$spokenWord\"). Hãy bật nhẹ luồng hơi ở cuối từ để câu nghe chuẩn bản xứ."
        }

        // 3-7: only blame a sound class when the spoken word actually lacks it,
        // so each tip matches the real difference instead of the target word alone.
        val sIpa = lookupIpa(s)
        fun lost(sound: String) = ipa.windowed(sound.length).count { it == sound } >
            sIpa.windowed(sound.length).count { it == sound }

        // 3. TH sounds (/θ/ or /ð/)
        if (lost("θ") || lost("ð")) {
            val isVoiced = ipa.contains("ð")
            return if (isVoiced) {
                "Âm /ð/ (TH hữu thanh)" to
                    "Đặt nhẹ đầu lưỡi giữa hai hàm răng và rung cổ họng khi đọc \"$expectedWord\" ($ipa), tránh đọc thành /d/ hoặc /z/ (máy nghe thành \"$spokenWord\")."
            } else {
                "Âm /θ/ (TH vô thanh)" to
                    "Đặt đầu lưỡi giữa hai hàm răng và thổi hơi nhẹ (không rung cổ) cho \"$expectedWord\" ($ipa), tránh đọc thành /t/ hoặc /s/ (máy nghe thành \"$spokenWord\")."
            }
        }

        // 4. /ʃ/ (sh) vs /s/ or /tʃ/ (ch)
        if (lost("ʃ")) {
            return "Âm /ʃ/ & /tʃ/ (tròn môi)" to
                "Chu môi ra phía trước rõ hơn khi phát âm \"$expectedWord\" ($ipa) để phân biệt với âm /s/ thường (máy nghe thành \"$spokenWord\")."
        }

        // 5. /dʒ/ or /ʒ/
        if (lost("ʒ")) {
            return "Âm /dʒ/ (rung + tròn môi)" to
                "Từ \"$expectedWord\" ($ipa) cần bật âm /dʒ/ tròn môi và rung cổ họng, tránh đọc nhẹ thành /z/."
        }

        // 6. Consonant clusters (str-, pr-, pl-, cr-, -sts, -sks): spoken word lost a cluster
        val cluster = Regex("(str|spr|pr|tr|cr|bl|pl|sk|st|kt)")
        val expectedClusters = cluster.findAll(e).map { it.value }.toList()
        if (expectedClusters.isNotEmpty() && expectedClusters.any { !s.contains(it) }) {
            return "Cụm phụ âm (Consonant cluster)" to
                "Từ \"$expectedWord\" ($ipa) có cụm phụ âm liền nhau. Đừng chèn âm \"ơ\" vào giữa, hãy nối mượt hai phụ âm sát nhau."
        }

        // 7. Long vowels: spoken word has fewer long vowels than the target
        if (lost("ː")) {
            return "Nguyên âm dài" to
                "Kéo dài nguyên âm rõ hơn trong \"$expectedWord\" ($ipa) và chú ý trọng âm chính (dấu ˈ) để không bị nhầm nghĩa."
        }

        // 8. Generic stress & articulation tip
        return "Phát âm & Trọng âm" to
            "Máy nghe \"$expectedWord\" ($ipa) gần giống \"$spokenWord\". Hãy nghe lại giọng mẫu ở tốc độ 0.8x và nhấn mạnh âm tiết sau dấu ˈ."
    }

    private fun levenshtein(a: String, b: String): Int {
        val m = a.length
        val n = b.length
        val dp = Array(m + 1) { IntArray(n + 1) }
        for (i in 0..m) dp[i][0] = i
        for (j in 0..n) dp[0][j] = j
        for (i in 1..m) {
            for (j in 1..n) {
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                dp[i][j] = min(
                    min(dp[i - 1][j] + 1, dp[i][j - 1] + 1),
                    dp[i - 1][j - 1] + cost
                )
            }
        }
        return dp[m][n]
    }
}
