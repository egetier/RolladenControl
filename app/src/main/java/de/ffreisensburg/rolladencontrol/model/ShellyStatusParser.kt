package de.ffreisensburg.rolladencontrol.model


object ShellyStatusParser {



    fun parse(
        json:String
    ):CoverStatus {


        return when {


            json.contains(
                "\"state\":\"opening\""
            )
            ->
                CoverStatus.OPENING



            json.contains(
                "\"state\":\"closing\""
            )
            ->
                CoverStatus.CLOSING



            json.contains(
                "\"state\":\"stopped\""
            )
            ->
                CoverStatus.STOPPED



            json.contains(
                "\"state\":\"open\""
            )
            ->
                CoverStatus.OPEN



            json.contains(
                "\"state\":\"closed\""
            )
            ->
                CoverStatus.CLOSED



            else ->
                CoverStatus.UNKNOWN


        }

    }


}