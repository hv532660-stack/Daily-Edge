package com.harsh.dailyedge

import java.util.Calendar

object Data {
    fun today(): Int = Calendar.getInstance().get(Calendar.DAY_OF_YEAR) % 7

    val verses = arrayOf(
        arrayOf("Come to me, all you who are weary and burdened, and I will give you rest.", "Matthew 11:28", "Rest is not weakness. Today, stop carrying what you can’t fix right now."),
        arrayOf("Do not worry about tomorrow, for tomorrow will worry about itself.", "Matthew 6:34", "Do today’s work fully. Worry adds no hours to your life."),
        arrayOf("With God all things are possible.", "Matthew 19:26", "Don’t shrink your goals to fit your current situation."),
        arrayOf("Ask, and it will be given to you; seek, and you will find.", "Matthew 7:7", "Make the ask you have been avoiding. Silence guarantees a no."),
        arrayOf("Whoever can be trusted with very little can also be trusted with much.", "Luke 16:10", "Small tasks done honestly build the reputation for big ones."),
        arrayOf("Let your light shine before others.", "Matthew 5:16", "Do good work openly. Quality speaks louder than claims."),
        arrayOf("Peace I leave with you; my peace I give you.", "John 14:27", "Calm is a decision you can make before the day starts.")
    )

    val tactics = arrayOf(
        arrayOf("Expect the Difficult Day", "Marcus Aurelius · Stoic emperor",
            "Each morning, Marcus reminded himself that he would meet rude, ungrateful, dishonest people, and that this was normal. Imagining trouble in advance removes the shock.",
            "His private notes, now called Meditations, show him doing this while leading an empire through war and plague. He saved his energy for responding well instead of being surprised.",
            "Before work, think of one thing likely to go wrong, such as a client who delays documents or a deadline that moves. Decide your calm response now. When it happens, you are already ready.",
            "Less stress, fewer emotional reactions, and a reputation for being steady when others panic."),
        arrayOf("Never Interrupt a Mistake", "Napoleon Bonaparte (attributed)",
            "A saying linked to Napoleon: when your opponent is making a mistake, do not stop him. Let it play out.",
            "At Austerlitz he deliberately looked weak on one flank, let the allies overextend, then struck the weakened centre.",
            "In a negotiation or argument, if the other side is overreaching or contradicting themselves, don’t rush to correct. Let them finish, then respond with facts.",
            "You win more arguments by talking less, and people reveal their real position."),
        arrayOf("Voluntary Hardship", "Sparta · the agoge",
            "Spartan boys trained with little food, little comfort and constant discipline, so real hardship felt familiar later.",
            "Spartan soldiers held the line at Thermopylae against far larger forces. Their calm came from practice, not luck.",
            "Do one small uncomfortable thing daily: a cold shower, an early wake-up, the task you are avoiding. Choose it before life forces it.",
            "Real mental toughness and the confidence of knowing you can handle discomfort."),
        arrayOf("Lead From the Front", "Alexander the Great",
            "People follow those who share the risk. Alexander fought beside his soldiers, not behind them.",
            "At the Hydaspes and in the Gedrosian desert he took the same hardships as his troops, which kept an army loyal through years far from home.",
            "If you lead a team or even a friend group, do the hard part first or alongside them. Don’t assign what you wouldn’t do.",
            "Loyalty, respect and a team that works without constant supervision."),
        arrayOf("Know Their Leverage First", "Harvey Specter · Suits",
            "Harvey never enters a negotiation without knowing what the other side wants, fears and can’t afford to lose.",
            "In the show he studies the opponent before the meeting, so he asks smart questions and never needs to bluff.",
            "Before discussing fees, salary or a deal, write down what the other person needs, their deadline and their alternatives. Then set your offer.",
            "Better deals, because you negotiate with information instead of nerves."),
        arrayOf("Never Act in Anger", "Vito Corleone · The Godfather",
            "Vito tells Michael that hatred clouds judgment. Make decisions cold, never hot.",
            "Vito stays patient after the attack on him and plans carefully. Sonny acts on temper and walks into a trap.",
            "If you feel angry about a message or a person, wait one night before replying. Write the reply, don’t send it, and read it again tomorrow.",
            "Fewer regrets, stronger relationships, and a calm image people trust."),
        arrayOf("Win Before the Fight", "Sun Tzu · The Art of War",
            "The best victory is the one that needs no battle. Preparation, position and timing decide results before the contest starts.",
            "Sun Tzu advised knowing yourself and the enemy, choosing the ground, and fighting only when the odds are set.",
            "Before an exam, interview or big meeting, spend double the time preparing and half the time worrying. Do the groundwork others skip.",
            "Success that looks effortless because the work was done early.")
    )

    val fallback = intArrayOf(R.drawable.bg_t0, R.drawable.bg_t1, R.drawable.bg_t2, R.drawable.bg_t3, R.drawable.bg_t4, R.drawable.bg_t5, R.drawable.bg_t6)

    // Uses your own image if you added res/drawable/<name>.jpg (img_verse, img_t0..img_t6), else the gradient
    fun pick(ctx: android.content.Context, name: String, fb: Int): Int {
        val id = ctx.resources.getIdentifier(name, "drawable", ctx.packageName)
        return if (id != 0) id else fb
    }
}
