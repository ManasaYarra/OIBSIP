package com.example.calculator;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private String expr = "";
    private boolean justEvaluated = false;
    private boolean error = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvDisplay = findViewById(R.id.tvDisplay);

        GridLayout grid = findViewById(R.id.grid);
        for (int i = 0; i < grid.getChildCount(); i++) {
            View child = grid.getChildAt(i);
            if (child instanceof Button) {
                child.setOnClickListener(v -> onPress(((Button) v).getText().toString()));
            }
        }
    }

    private boolean isOp(char c) {
        return c == '+' || c == '−' || c == '×' || c == '÷';
    }

    private void onPress(String t) {
        if (t.equals("C")) { reset(); return; }
        if (error) reset();

        if (t.matches("[0-9]")) {
            if (justEvaluated) { expr = ""; justEvaluated = false; }
            expr += t;
        } else if (t.equals(".")) {
            if (justEvaluated) { expr = ""; justEvaluated = false; }
            int i = expr.length() - 1;
            while (i >= 0 && !isOp(expr.charAt(i))) i--;
            String lastNum = expr.substring(i + 1);
            if (lastNum.isEmpty()) expr += "0.";
            else if (!lastNum.contains(".")) expr += ".";
        } else if (t.equals("⌫")) {
            if (justEvaluated) { reset(); return; }
            if (!expr.isEmpty()) expr = expr.substring(0, expr.length() - 1);
        } else if (t.equals("=")) {
            if (expr.isEmpty()) return;
            if (isOp(expr.charAt(expr.length() - 1)))
                expr = expr.substring(0, expr.length() - 1);
            try {
                double r = evaluate(expr);
                String s = (r == (long) r) ? String.valueOf((long) r) : String.valueOf(r);
                expr = s.replace('-', '−');
                justEvaluated = true;
            } catch (ArithmeticException e) {
                error = true;
                tvDisplay.setText("Error");
                return;
            } catch (Exception e) {
                reset();
                return;
            }
        } else { // operator
            justEvaluated = false;
            if (expr.isEmpty()) return;
            char last = expr.charAt(expr.length() - 1);
            if (isOp(last)) expr = expr.substring(0, expr.length() - 1) + t;
            else expr += t;
        }
        tvDisplay.setText(expr.isEmpty() ? "0" : expr);
    }

    private double evaluate(String s) {
        ArrayList<Double> nums = new ArrayList<>();
        ArrayList<Character> ops = new ArrayList<>();
        StringBuilder num = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (isOp(c) && !(i == 0 && c == '−')) {
                nums.add(Double.parseDouble(num.toString().replace('−', '-')));
                ops.add(c);
                num.setLength(0);
            } else {
                num.append(c);
            }
        }
        nums.add(Double.parseDouble(num.toString().replace('−', '-')));

        // Pass 1: × and ÷ first
        ArrayList<Double> n2 = new ArrayList<>();
        ArrayList<Character> o2 = new ArrayList<>();
        n2.add(nums.get(0));
        for (int i = 0; i < ops.size(); i++) {
            char o = ops.get(i);
            double b = nums.get(i + 1);
            int last = n2.size() - 1;
            if (o == '×') {
                n2.set(last, n2.get(last) * b);
            } else if (o == '÷') {
                if (b == 0) throw new ArithmeticException();
                n2.set(last, n2.get(last) / b);
            } else {
                o2.add(o);
                n2.add(b);
            }
        }

        // Pass 2: + and −
        double r = n2.get(0);
        for (int i = 0; i < o2.size(); i++) {
            r = (o2.get(i) == '+') ? r + n2.get(i + 1) : r - n2.get(i + 1);
        }
        return r;
    }

    private void reset() {
        expr = "";
        error = false;
        justEvaluated = false;
        tvDisplay.setText("0");
    }
}