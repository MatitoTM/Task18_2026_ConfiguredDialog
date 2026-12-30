package com.example.task18_2026_configureddialog;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * המסך הראשי של אפליקציית תכנון "ערב בילוי".
 * מנהל את הצגת הבחירות ואת פתיחת תיבות הדו-שיח המוגדרות עבור המשתמש.
 */
public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    LinearLayout mainLayout;
    TextView tvSummary, tvItems;
    Button btnStyle, btnItems, btnPersonalMsg, btnReset;

    String[] styleOptions = {"סרט", "מסעדה", "הופעה", "טיול לילי"};
    int[] styleColors = {
            Color.parseColor("#DBEAFE"), // כחול בהיר - סרט
            Color.parseColor("#FEF3C7"), // צהוב בהיר - מסעדה
            Color.parseColor("#EDE9FE"), // סגול בהיר - הופעה
            Color.parseColor("#D1FAE5")  // ירוק בהיר - טיול לילי
    };
    String[] itemOptions = {"פופקורן", "שתייה קלה", "חטיפים", "שמיכה", "מטען נייד"};
    boolean[] checkedItems = new boolean[itemOptions.length];


    /**
     * מנפחת את קובץ התפריט הכללי ומציגה אותו בסרגל העליון.
     *
     * @param menu התפריט שבו יוטמעו פריטי התפריט.
     * @return את תוצאת מחלקת האב (super.onCreateOptionsMenu(menu)), שמחזירה כברירת מחדל true כדי להציג את התפריט.
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main,menu);
        return super.onCreateOptionsMenu(menu);
    }

    /**
     * מטפלת בבחירת פריט מתוך התפריט הכללי ומעבירה למסך הקרדיטים.
     *
     * @param item הפריט שנבחר בתפריט.
     * @return את תוצאת הטיפול של מחלקת האב (super.onOptionsItemSelected(item), שמחזירה כברירת מחדל false).
     */
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menu_credits) {
            Intent si = new Intent(this, CreditsActivity.class);
            startActivity(si);
            return super.onOptionsItemSelected(item);
        }
        return super.onOptionsItemSelected(item);
    }


    /**
     * מאתחל את המסך, מקשר את רכיבי התצוגה ומגדיר מאזינים ללחיצות על הכפתורים.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.main);
        tvSummary = findViewById(R.id.tvSummary);
        tvItems = findViewById(R.id.tvItems);

        btnStyle = findViewById(R.id.btnStyle);
        btnItems = findViewById(R.id.btnItems);
        btnPersonalMsg = findViewById(R.id.btnPersonalMsg);
        btnReset = findViewById(R.id.btnReset);

        btnStyle.setOnClickListener(this);
        btnItems.setOnClickListener(this);
        btnPersonalMsg.setOnClickListener(this);
        btnReset.setOnClickListener(this);
    }

    /**
     * מטפל בלחיצות על ארבעת כפתורי המסך הראשי ומפעיל את תיבת הדו-שיח המתאימה.
     *
     * @param view הכפתור שעליו לחץ המשתמש.
     */
    @Override
    public void onClick(View view) {
        int id = view.getId();

        if (id == R.id.btnStyle) {
            showStyleDialog();
        } else if (id == R.id.btnItems) {
            showItemsDialog();
        } else if (id == R.id.btnPersonalMsg) {
            showPersonalMsgDialog();
        } else if (id == R.id.btnReset) {
            showResetDialog();
        }
    }

    /**
     * מציג תיבת דו-שיח לבחירת סגנון בילוי אחד מתוך הרשימה.
     * בעת בחירה התיבה נסגרת מיד, טקסט הסיכום מתעדכן וצבע הרקע משתנה בהתאם.
     */
    private void showStyleDialog() {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setCancelable(false);
        adb.setTitle("בחירת סגנון הבילוי");

        adb.setItems(styleOptions, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                tvSummary.setText("סגנון הבילוי שנבחר: " + styleOptions[which]);
                mainLayout.setBackgroundColor(styleColors[which]);
            }
        });
        adb.setNegativeButton("ביטול", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        adb.create().show();
    }

    /**
     * מציג תיבת דו-שיח לבחירה מרובה של פריטי כיבוד וציוד.
     * הבחירות מתעדכנות במסך ומופרדות בפסיקים רק בלחיצה על "אישור".
     */
    private void showItemsDialog() {
        boolean[] tempChecked = new boolean[checkedItems.length];
        for (int i = 0; i < checkedItems.length; i++) {
            tempChecked[i] = checkedItems[i];
        }

        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setCancelable(false);
        adb.setTitle("תפריט כיבוד/ציוד");

        adb.setMultiChoiceItems(itemOptions, tempChecked, new DialogInterface.OnMultiChoiceClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                tempChecked[which] = isChecked;
            }
        });

        adb.setPositiveButton("אישור", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                checkedItems = tempChecked;
                String result = "";

                for (int i = 0; i < itemOptions.length; i++) {
                    if (checkedItems[i]) {
                        if (!result.isEmpty()) {
                            result += ", ";
                        }
                        result += itemOptions[i];
                    }
                }

                if (result.isEmpty()) {
                    tvItems.setText("");
                } else {
                    tvItems.setText("כיבוד/ציוד: " + result);
                }
            }
        });

        adb.setNegativeButton("ביטול", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        adb.create().show();
    }

    /**
     * מציג תיבת דו-שיח עם שדה קלט להזנת שם המשתמש.
     * בלחיצה על "אישור" מוצגת הודעת Toast חגיגית עם השם שהוזן.
     */
    private void showPersonalMsgDialog() {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setCancelable(false);
        adb.setTitle("הודעה אישית");
        adb.setMessage("הזן את שמך:");

        final EditText etName = new EditText(this);
        etName.setHint("הקלד את שמך כאן");
        adb.setView(etName);

        adb.setPositiveButton("אישור", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String name = etName.getText().toString();
                if (name.isEmpty()) {
                    Toast.makeText(MainActivity.this, "לא הוזן שם", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "תהנה בבילוי, " + name + "!", Toast.LENGTH_LONG).show();
                }
            }
        });

        adb.setNegativeButton("ביטול", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        adb.create().show();
    }

    /**
     * מציג תיבת דו-שיח לאישור איפוס כל בחירות המשתמש.
     * אישור מחזיר את הרקע ללבן, מנקה את הטקסטים ואת הבחירות השמורות ומציג Toast.
     */
    private void showResetDialog() {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setCancelable(false);
        adb.setTitle("איפוס תכנון");
        adb.setMessage("האם אתה בטוח שברצונך לאפס את כל הבחירות?");

        adb.setPositiveButton("אישור", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                mainLayout.setBackgroundColor(Color.WHITE);
                tvSummary.setText("");
                tvItems.setText("");
                checkedItems = new boolean[itemOptions.length];
                Toast.makeText(MainActivity.this, "התכנון אופס בהצלחה", Toast.LENGTH_SHORT).show();
            }
        });

        adb.setNegativeButton("ביטול", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        adb.create().show();
    }

}