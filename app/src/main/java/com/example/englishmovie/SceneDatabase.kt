package com.example.englishmovie


data class SubtitleItem(
    val startTime: Int,
    val endTime: Int,
    val text: String
)

data class WordItem(
    val word: String,
    val explanation: String
)

data class MovieScene(
    val id: Int,
    val title: String,
    val description: String,
    val genre: String,
    val ageRange: String,
    val englishLevel: String,
    val posterUrl: String,
    val videoUrl: String,

    val subtitles: List<SubtitleItem> = emptyList(),
    val words: List<WordItem> = emptyList()
)

object SceneDatabase {

    val scenes: List<MovieScene> = listOf(

        MovieScene(
            id = 1,
            title = "Harry Potter",
            description = "Harry, Rone and Hermione visit Hagrid",
            genre = "Fantasy",
            ageRange = "13-15",
            englishLevel = "B1",
            posterUrl = "https://i.pinimg.com/1200x/e4/d7/27/e4d72732cd90d6061472d056c0e96d28.jpg",   // ← замени на свою
            videoUrl = "https://files.catbox.moe/jhf46e.mp4",

            subtitles = listOf(
                SubtitleItem(14, 18, "Hagrid! Oh, hello. Sorry, don't wish to be rude, but I'm in no fit state to entertain today."),
                SubtitleItem(18, 22, "We know about the Philosopher's Stone!"),
                SubtitleItem(26, 28, "We think Snape's trying to steal it."),
                SubtitleItem(28, 31, "Blimey, you're not still on about him, are you? "),
                SubtitleItem(31, 34, "Hagrid, we know he's after the Stone, we just don't know why."),
                SubtitleItem(34, 40, "Snape is one of the teachers protecting the Stone. He's not about to steal it."),
                SubtitleItem(40, 45, "What? You heard. Right, come on now. I'm a bit preoccupied today."),
                SubtitleItem(45, 50, "Wait a minute. One of the teachers? Of course! There are other things defending the Stone, aren't there?"),
                SubtitleItem(50, 53, "Spells, enchantments."),
                SubtitleItem(54, 59, "That's right. Waste of bloody time, if you ask me.Ain't no one gonna get past Fluffy."),
                SubtitleItem(59, 1*60+7, "Ain't a soul knows how. 'Cept for me and Dumbledore. I shouldn't have told you that. I should not have told you that."),
                SubtitleItem(1*60+19, 1*60+23, "Uh, Hagrid. What exactly is that?"),
                SubtitleItem(1*60+23, 1*60+31, "That? It's a — It's a... I know what that is. But, Hagrid, how did you get one?"),
                SubtitleItem(1*60+31, 1*60+39, "I won it. Off a stranger I met down the pub. Seemed quite glad to be rid of it, as a matter of fact."),
                SubtitleItem(2*60, 2*60+10, "Is that... a dragon? That's not just a dragon. That's a Norwegian Ridgeback."),
                SubtitleItem(2*60+10, 2*60+18, "My brother Charlie works with these in Romania. Isn't he beautiful? Oh bless him. Look, he knows his mummy."),
                SubtitleItem(2*60+18, 2*60+21, "Hello, Norbert. Norbert?"),
                SubtitleItem(2*60+21, 2*60+35, "Yeah, well, he's gotta have a name, don't he? Don't you, Norbert? Hey? Ooh!"),
                SubtitleItem(2*60+35, 2*60+38, "He'll have to be trained up a bit, of course. "),
                SubtitleItem(2*60+42, 2*60+44, "Who's that?"),
                SubtitleItem(2*60+46, 2*60+50, "Malfoy. Oh dear"),
            ),

            words = listOf(
                WordItem("preoccupied", "thinking about something else and worried"),
                WordItem("blimey", "British expression of surprise (like 'wow' or 'oh my god')"),
                WordItem("ain't", "informal way to say 'is not' or 'are not'"),
                WordItem("gotta", "informal way to say 'have got to' = must"),
                WordItem("bless him", "expression used when you think something or someone is cute or sweet"),
                WordItem("in no fit state", "not in a good condition to do something"),
                WordItem("get rid of", "to remove or throw away something you don't want"),
                WordItem("waste of time", "something that is not worth doing")
            )
        ),


        MovieScene(
            id = 3,
            title = "The Office",
            description = "Michael tries to teach diversity but everything goes wrong",
            genre = "Comedy",
            ageRange = "16-18",
            englishLevel = "B2",
            posterUrl = "https://i.pinimg.com/736x/d6/15/b7/d615b7a1fd84a1f428b163d548b3b317.jpg",
            videoUrl = "https://files.catbox.moe/6i3f70.mp4",

            subtitles = listOf(
                SubtitleItem(0, 6, "Oh man. Am I a woman? Yes. Yes. How embarrassing is it? That's not fair."),
                SubtitleItem(6, 12, "It's not fair. Thank you. Thank you very much. Good."),
                SubtitleItem(12, 20, "So, am I a hunter gatherer culture? No. Do I live near a harbor or an ocean? No."),
                SubtitleItem(20, 26, "No. I'm inland. Am I mountainous? No."),
                SubtitleItem(26, 31, "Am I nomadic? No."),
                SubtitleItem(31, 40, "Okay, I think I got this. I am treated in a foreign way with a great deal of prejudice."),
                SubtitleItem(40, 51, "Am I one of those tribes in Africa? No. But I am human, right? I could be French."),
                SubtitleItem(51, 62, "Damn it, Jim. That's not funny, Jim."),
                SubtitleItem(62, 64, "Okay, here we go. Breakthrough radar."),
                SubtitleItem(64, 71, "What happened? It didn't have anything to do with race. Let's keep on track."),
                SubtitleItem(71, 75, "Keep on point. Let's do it.")
            ),

            words = listOf(
                WordItem("embarrassing", "making you feel ashamed or uncomfortable"),
                WordItem("hunter-gatherer", "a person or group that survives by hunting animals and collecting food"),
                WordItem("harbor", "a place where ships are kept safe"),
                WordItem("nomadic", "moving from place to place without a permanent home"),
                WordItem("prejudice", "an unfair negative opinion about someone or something"),
                WordItem("inland", "located away from the sea or ocean"),
                WordItem("breakthrough", "an important discovery or progress"),
                WordItem("keep on track", "to stay focused on something")
            )
        ),




        MovieScene(
            id = 4,
            title = "The Lion King",
            description = "Simba and Scar conversation",
            genre = "Adventure",
            ageRange = "13-15",
            englishLevel = "B2",
            posterUrl = "https://i.pinimg.com/736x/a3/a7/f3/a3a7f3162e9d7564f1837e5fccac672b.jpg",
            videoUrl = "https://files.catbox.moe/dibhvz.mp4",

            subtitles = listOf(
                SubtitleItem(0,7,"we'll be king then you can chase those slobbering mangy stupid poachers from dawn until dusk"),
                SubtitleItem(14, 17, "Hey Uncle Scar, guess what"),
                SubtitleItem(17, 19, "I despise guessing games"),
                SubtitleItem(19, 21, "i am gonna be the king of Pride Rock"),
                SubtitleItem(24, 26, "My daddy showed me the whole Kingdom"),
                SubtitleItem(26, 29, "and i am gonna rule it all"),
                SubtitleItem(30, 35, "well forgive me for not leaping for joy in bad back you know "),
                SubtitleItem(35, 39, " ankle scar when I'm  King what does that make you"),
                SubtitleItem(40, 42, "A monkey's uncle"),
                SubtitleItem(42, 43, "you're so weird"),
                SubtitleItem(43, 46, "you have no idea"),
                SubtitleItem(47, 54, "so your father showed you the whole kingdom did he everything he didn't show you what's beyond that rise of the northern border"),
                SubtitleItem(54, 58, "no he said I can't go there"),
                SubtitleItem(58, 1*60+1, " and he's absolutely right far too dangerous "),
                SubtitleItem(1*60+1, 1*60+3, "only the bravest lions go there "),
                SubtitleItem(1*60+3, 1*60+4, " Oh i am brave,what's up "),
                SubtitleItem(1*60+4, 1*60+8, "I'm Simba,I promised to not tell you"),
                SubtitleItem(1*60+8, 1*60+14, "why not? I'm only looking out for the well-being of my favorite nephew"),
                SubtitleItem(1*60+14, 1*60+23, "right I'm your only nephew" + "   " + "you're all the more reason for me to be protective an elephant graveyard is no place for the young prince"),
                SubtitleItem(1*60+23, 1*60+29, " Oh oops you know is that what oh yeah I've said too much"),
                SubtitleItem(1*60+29, 1*60+38, "well I suppose you would found out sooner or later. You being so clever I don't know well just do me one favor promise"),
                SubtitleItem(1*60+38, 1*60+45, "me you'll never visit that dreadful place no problem there's a good man"),
                SubtitleItem(1*60+45, 1*60+50, "you run along now and have fun, and remember its our little secret")
            ),

            words = listOf(
                WordItem("poachers", "people who hunt animals illegally"),
                WordItem("slobbering", "producing a lot of saliva in an unpleasant way"),
                WordItem("mangy", "dirty and unhealthy, usually about animals"),
                WordItem("leaping for joy", "jumping because you are extremely happy"),
                WordItem("well-being", "a person's health, happiness, and overall condition"),
                WordItem("protective", "wanting to keep someone safe from harm"),
                WordItem("dreadful", "extremely bad or unpleasant")
            )


        ),

        MovieScene(
            id = 5,
            title = "Stranger Things",
            description = "Mike and Eleven",
            genre = "Drama",
            ageRange = "16-18",
            englishLevel = "B2",
            posterUrl = "https://i.pinimg.com/736x/91/17/75/9117751636528b25a7b4687cab63572d.jpg",
            videoUrl = "https://files.catbox.moe/ynxnxw.mp4",

            subtitles = listOf(
                SubtitleItem(2, 9, "Does that hurt? Not bad. You're gonna have an awesome scar."),
                SubtitleItem(9, 19, "You'll look even more badass. Bitchin'. Yeah, bitchin'."),
                SubtitleItem(19, 29, "Yeah? I've been meaning to tell you something. It's just, being broken up, it's been hard."),
                SubtitleItem(29, 37, "And I like that you and Max are friends now. It's just, I was jealous at first, and angry."),
                SubtitleItem(37, 45, "And that's why I said all that stupid stuff. I wanted you all to myself. And now I realize how unfair and selfish that is."),
                SubtitleItem(45, 56, "And I'm sorry. I've never felt like this with anyone before."),
                SubtitleItem(56, 1*60+4, "You know, they do say it makes you crazy. What makes you crazy?"),
                SubtitleItem(1*60+4, 1*60+9, "You never heard that phrase? Like, 'something makes you crazy'?"),
                SubtitleItem(1*60+9, 1*60+14, "Girlfriends? No, not girlfriends. Boyfriends? No, not that either."),
                SubtitleItem(1*60+14, 1*60+21, "It's like a feeling. Something old people say to each other."),
                SubtitleItem(1*60+21, 1*60+26, "What I wanna say is... that I just... I know that I...")
            ),

            words = listOf(
                WordItem("awesome", "extremely good or impressive"),
                WordItem("badass", "someone or something very cool, strong, or impressive (informal)"),
                WordItem("bitchin'", "slang word meaning very cool or excellent"),
                WordItem("broken up", "ended a romantic relationship"),
                WordItem("jealous", "feeling upset because someone has something you want"),
                WordItem("selfish", "caring only about yourself and not others"),
                WordItem("unfair", "not just or not right"),
                WordItem("phrase", "a small group of words with a meaning")
            )


        )


    )
}