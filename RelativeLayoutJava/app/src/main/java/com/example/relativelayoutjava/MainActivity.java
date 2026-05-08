package com.example.relativelayoutjava;

import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1️⃣ Create RelativeLayout
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.MATCH_PARENT
        ));
        relativeLayout.setPadding(20, 20, 20, 20);

        // ================= BUTTON 1 =================
        Button btn1 = new Button(this);
        btn1.setText("BUTTON1");
        btn1.setId(Button.generateViewId());

        RelativeLayout.LayoutParams btn1Params =
                new RelativeLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );
        btn1Params.addRule(RelativeLayout.ALIGN_PARENT_START);
        btn1Params.addRule(RelativeLayout.ALIGN_PARENT_TOP);

        relativeLayout.addView(btn1, btn1Params);

        // ================= BUTTON 7 =================
        Button btn7 = new Button(this);
        btn7.setText("BUTTON7");
        btn7.setId(Button.generateViewId());

        RelativeLayout.LayoutParams btn7Params =
                new RelativeLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );
        btn7Params.addRule(RelativeLayout.ALIGN_PARENT_END);
        btn7Params.addRule(RelativeLayout.ALIGN_PARENT_TOP);

        relativeLayout.addView(btn7, btn7Params);

        // ================= BUTTON 3 =================
        Button btn3 = new Button(this);
        btn3.setText("BUTTON3");
        btn3.setId(Button.generateViewId());

        RelativeLayout.LayoutParams btn3Params =
                new RelativeLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );
        btn3Params.addRule(RelativeLayout.CENTER_VERTICAL);
        btn3Params.addRule(RelativeLayout.ALIGN_PARENT_START);

        relativeLayout.addView(btn3, btn3Params);

        // ================= BUTTON 5 =================
        Button btn5 = new Button(this);
        btn5.setText("BUTTON5");
        btn5.setId(Button.generateViewId());

        RelativeLayout.LayoutParams btn5Params =
                new RelativeLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );
        btn5Params.addRule(RelativeLayout.CENTER_IN_PARENT);

        relativeLayout.addView(btn5, btn5Params);

        // ================= BUTTON 2 =================
        Button btn2 = new Button(this);
        btn2.setText("BUTTON2");
        btn2.setId(Button.generateViewId());

        RelativeLayout.LayoutParams btn2Params =
                new RelativeLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );
        btn2Params.addRule(RelativeLayout.CENTER_VERTICAL);
        btn2Params.addRule(RelativeLayout.ALIGN_PARENT_END);

        relativeLayout.addView(btn2, btn2Params);

        // ================= BUTTON 6 =================
        Button btn6 = new Button(this);
        btn6.setText("BUTTON6");
        btn6.setId(Button.generateViewId());

        RelativeLayout.LayoutParams btn6Params =
                new RelativeLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );
        btn6Params.addRule(RelativeLayout.BELOW, btn5.getId());
        btn6Params.addRule(RelativeLayout.CENTER_HORIZONTAL);
        btn6Params.topMargin = 40;

        relativeLayout.addView(btn6, btn6Params);

        // ================= BUTTON 4 =================
        Button btn4 = new Button(this);
        btn4.setText("BUTTON4");
        btn4.setId(Button.generateViewId());

        RelativeLayout.LayoutParams btn4Params =
                new RelativeLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );
        btn4Params.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM);

        relativeLayout.addView(btn4, btn4Params);

        // 4️⃣ Set layout to activity
        setContentView(relativeLayout);
    }
}
