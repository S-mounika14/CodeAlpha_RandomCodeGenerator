package com.example.randomquotegenerator;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView quoteText;
    private TextView authorText;
    private Button newQuoteButton;
    private CardView quoteCard;
    private ArrayList<Quote> quotes;
    private Random random;
    private int currentQuoteIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        initQuotes();
        displayRandomQuote();

        newQuoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                animateQuoteChange();
            }
        });
    }

    private void initViews() {
        quoteText = findViewById(R.id.quoteText);
        authorText = findViewById(R.id.authorText);
        newQuoteButton = findViewById(R.id.newQuoteButton);
        quoteCard = findViewById(R.id.quoteCard);
        random = new Random();
    }

    private void initQuotes() {
        quotes = new ArrayList<>();
        quotes.add(new Quote("The only way to do great work is to love what you do.", "Steve Jobs"));
        quotes.add(new Quote("Life is what happens to you while you're busy making other plans.", "John Lennon"));
        quotes.add(new Quote("The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"));
        quotes.add(new Quote("It is during our darkest moments that we must focus to see the light.", "Aristotle"));
        quotes.add(new Quote("The way to get started is to quit talking and begin doing.", "Walt Disney"));
        quotes.add(new Quote("The best way to get started is to quit talking and begin doing.", "Walt Disney"));
        quotes.add(new Quote("Your time is limited, so don’t waste it living someone else’s life.", "Steve Jobs"));
        quotes.add(new Quote("Don’t let yesterday take up too much of today.", "Will Rogers"));
        quotes.add(new Quote("The purpose of our lives is to be happy.", "Dalai Lama"));
        quotes.add(new Quote("Life is what happens when you’re busy making other plans.", "John Lennon"));
        quotes.add(new Quote("Get busy living or get busy dying.", "Stephen King"));
        quotes.add(new Quote("You only live once, but if you do it right, once is enough.", "Mae West"));
        quotes.add(new Quote("Many of life’s failures are people who did not realize how close they were to success when they gave up.", "Thomas Edison"));
        quotes.add(new Quote("If you want to live a happy life, tie it to a goal, not to people or things.", "Albert Einstein"));
        quotes.add(new Quote("Never let the fear of striking out keep you from playing the game.", "Babe Ruth"));
        quotes.add(new Quote("Money and success don’t change people; they merely amplify what is already there.", "Will Smith"));
        quotes.add(new Quote("In order to write about life first you must live it.", "Ernest Hemingway"));
        quotes.add(new Quote("Turn your wounds into wisdom.", "Oprah Winfrey"));
        quotes.add(new Quote("The big lesson in life, baby, is never be scared of anyone or anything.", "Frank Sinatra"));
        quotes.add(new Quote("Believe you can and you’re halfway there.", "Theodore Roosevelt"));
    }

    private void displayRandomQuote() {
        int newIndex;
        do {
            newIndex = random.nextInt(quotes.size());
        } while (newIndex == currentQuoteIndex && quotes.size() > 1);

        currentQuoteIndex = newIndex;
        Quote selectedQuote = quotes.get(currentQuoteIndex);

        quoteText.setText("\"" + selectedQuote.getText() + "\"");
        authorText.setText("— " + selectedQuote.getAuthor());
    }

    private void animateQuoteChange() {
        newQuoteButton.setEnabled(false);

        // Fade out animation
        ObjectAnimator fadeOut = ObjectAnimator.ofFloat(quoteCard, "alpha", 1f, 0f);
        fadeOut.setDuration(200);
        fadeOut.setInterpolator(new DecelerateInterpolator());

        fadeOut.addListener(new android.animation.AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(android.animation.Animator animation) {
                displayRandomQuote();

                // Fade in animation
                ObjectAnimator fadeIn = ObjectAnimator.ofFloat(quoteCard, "alpha", 0f, 1f);
                fadeIn.setDuration(300);
                fadeIn.setInterpolator(new DecelerateInterpolator());

                fadeIn.addListener(new android.animation.AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(android.animation.Animator animation) {
                        newQuoteButton.setEnabled(true);
                    }
                });

                fadeIn.start();
            }
        });

        fadeOut.start();
    }
}
