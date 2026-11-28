package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.getmaya.android.R;
import defpackage.AbstractC3941ev2;
import defpackage.AbstractC8521xE1;
import defpackage.C0556Fi1;
import defpackage.InterfaceC5752m91;
import defpackage.P81;
import defpackage.U81;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC5752m91, AbsListView.SelectionBoundsAdjuster {
    public U81 N;
    public ImageView O;
    public RadioButton P;
    public TextView Q;
    public CheckBox R;
    public TextView S;
    public ImageView T;
    public ImageView U;
    public LinearLayout V;
    public final Drawable W;
    public final int a0;
    public final Context b0;
    public boolean c0;
    public final Drawable d0;
    public final boolean e0;
    public LayoutInflater f0;
    public boolean g0;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0556Fi1 r = C0556Fi1.r(getContext(), attributeSet, AbstractC8521xE1.n, R.attr.listMenuViewStyle, 0);
        this.W = r.k(5);
        TypedArray typedArray = (TypedArray) r.P;
        this.a0 = typedArray.getResourceId(1, -1);
        this.c0 = typedArray.getBoolean(7, false);
        this.b0 = context;
        this.d0 = r.k(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.e0 = obtainStyledAttributes.hasValue(0);
        r.v();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f0 == null) {
            this.f0 = LayoutInflater.from(getContext());
        }
        return this.f0;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.T;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0125  */
    @Override // defpackage.InterfaceC5752m91
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(U81 u81) {
        boolean z;
        String sb;
        boolean z2;
        this.N = u81;
        int i = 0;
        setVisibility(u81.isVisible() ? 0 : 8);
        setTitle(u81.e);
        setCheckable(u81.isCheckable());
        if (u81.n.n()) {
            if ((u81.n.m() ? u81.j : u81.h) != 0) {
                z = true;
                u81.n.m();
                if (z) {
                    U81 u812 = this.N;
                    if (u812.n.n()) {
                        if ((u812.n.m() ? u812.j : u812.h) != 0) {
                            z2 = true;
                        }
                    }
                    z2 = false;
                }
                i = 8;
                if (i == 0) {
                    TextView textView = this.S;
                    U81 u813 = this.N;
                    char c = u813.n.m() ? u813.j : u813.h;
                    if (c == 0) {
                        sb = "";
                    } else {
                        P81 p81 = u813.n;
                        Resources resources = p81.a.getResources();
                        StringBuilder sb2 = new StringBuilder();
                        if (ViewConfiguration.get(p81.a).hasPermanentMenuKey()) {
                            sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                        }
                        int i2 = p81.m() ? u813.k : u813.i;
                        U81.a(i2, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb2);
                        U81.a(i2, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb2);
                        U81.a(i2, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb2);
                        U81.a(i2, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb2);
                        U81.a(i2, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb2);
                        U81.a(i2, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb2);
                        if (c == '\b') {
                            sb2.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                        } else if (c == '\n') {
                            sb2.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                        } else if (c != ' ') {
                            sb2.append(c);
                        } else {
                            sb2.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                        }
                        sb = sb2.toString();
                    }
                    textView.setText(sb);
                }
                if (this.S.getVisibility() != i) {
                    this.S.setVisibility(i);
                }
                setIcon(u81.getIcon());
                setEnabled(u81.isEnabled());
                setSubMenuArrowVisible(u81.hasSubMenu());
                setContentDescription(u81.q);
            }
        }
        z = false;
        u81.n.m();
        if (z) {
        }
        i = 8;
        if (i == 0) {
        }
        if (this.S.getVisibility() != i) {
        }
        setIcon(u81.getIcon());
        setEnabled(u81.isEnabled());
        setSubMenuArrowVisible(u81.hasSubMenu());
        setContentDescription(u81.q);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.U;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.U.getLayoutParams();
        rect.top = this.U.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // defpackage.InterfaceC5752m91
    public U81 getItemData() {
        return this.N;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Field field = AbstractC3941ev2.a;
        setBackground(this.W);
        TextView textView = (TextView) findViewById(R.id.title);
        this.Q = textView;
        int i = this.a0;
        if (i != -1) {
            textView.setTextAppearance(this.b0, i);
        }
        this.S = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.T = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.d0);
        }
        this.U = (ImageView) findViewById(R.id.group_divider);
        this.V = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.O != null && this.c0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.O.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.P == null && this.R == null) {
            return;
        }
        if ((this.N.x & 4) != 0) {
            if (this.P == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.P = radioButton;
                LinearLayout linearLayout = this.V;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.P;
            view = this.R;
        } else {
            if (this.R == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.R = checkBox;
                LinearLayout linearLayout2 = this.V;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.R;
            view = this.P;
        }
        if (z) {
            compoundButton.setChecked(this.N.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.R;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.P;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.N.x & 4) != 0) {
            if (this.P == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.P = radioButton;
                LinearLayout linearLayout = this.V;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.P;
        } else {
            if (this.R == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.R = checkBox;
                LinearLayout linearLayout2 = this.V;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.R;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.g0 = z;
        this.c0 = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.U;
        if (imageView != null) {
            imageView.setVisibility((this.e0 || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.N.n.getClass();
        boolean z = this.g0;
        if (z || this.c0) {
            ImageView imageView = this.O;
            if (imageView == null && drawable == null && !this.c0) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.O = imageView2;
                LinearLayout linearLayout = this.V;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.c0) {
                this.O.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.O;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.O.getVisibility() != 0) {
                this.O.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.Q.getVisibility() != 8) {
                this.Q.setVisibility(8);
            }
        } else {
            this.Q.setText(charSequence);
            if (this.Q.getVisibility() != 0) {
                this.Q.setVisibility(0);
            }
        }
    }
}
