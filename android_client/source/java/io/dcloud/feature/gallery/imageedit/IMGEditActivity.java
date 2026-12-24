package io.dcloud.feature.gallery.imageedit;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import com.facebook.common.util.UriUtil;
import com.taobao.weex.common.Constants;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.p038p.AbstractC1777a0;
import io.dcloud.p038p.AbstractC1814f2;
import io.dcloud.p038p.AbstractC1901t2;
import io.dcloud.p038p.C1793c2;
import io.dcloud.p038p.C1821g2;
import io.dcloud.p038p.C1895s2;
import io.dcloud.p038p.EnumC1853l2;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class IMGEditActivity extends AbstractActivityC1491a {

    /* renamed from: j */
    private boolean f958j = false;

    /* renamed from: k */
    private int f959k = 0;

    /* renamed from: l */
    private int f960l = 0;

    /* renamed from: m */
    private int f961m = 80;

    /* renamed from: n */
    private boolean f962n = true;

    /* renamed from: o */
    private boolean f963o = false;

    /* renamed from: p */
    private String f964p;

    /* renamed from: q */
    int f965q;

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a, io.dcloud.p038p.C1847k2.b
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo1253a() {
        super.mo1253a();
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a, io.dcloud.p038p.C1847k2.b
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo1257b() {
        super.mo1257b();
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: c */
    public /* bridge */ /* synthetic */ void mo1260c(int i) {
        super.mo1260c(i);
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: e */
    public void mo1261e() {
        finish();
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: f */
    public void mo1262f() {
        if (!this.f958j) {
            this.f966a.m1304a();
            mo1258b(this.f966a.getMode() == EnumC1853l2.CLIP ? 1 : 0);
        } else if (PdrUtil.isEmpty(this.f964p) || !this.f964p.equals("camera")) {
            finish();
        } else {
            startActivityForResult(new Intent("android.media.action.IMAGE_CAPTURE"), 0, ActivityOptionsCompat.makeCustomAnimation(this, 0, 0).toBundle());
        }
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: g */
    public void mo1263g() {
        JSONObject jSONObject;
        int i;
        String stringExtra = getIntent().getStringExtra("IMAGE_CROP");
        this.f965q = getIntent().getIntExtra("IMAGE_MEDIA_ID", 0);
        if (TextUtils.isEmpty(stringExtra)) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(stringExtra);
            } catch (JSONException unused) {
            }
        }
        if (jSONObject != null && jSONObject.length() > 1) {
            Pattern patternCompile = Pattern.compile("[^0-9]");
            try {
                this.f959k = Integer.parseInt(patternCompile.matcher(jSONObject.optString("width")).replaceAll(""));
                this.f960l = Integer.parseInt(patternCompile.matcher(jSONObject.optString("height")).replaceAll(""));
            } catch (Exception unused2) {
            }
            this.f961m = jSONObject.optInt(Constants.Name.QUALITY, 80);
            this.f962n = jSONObject.optBoolean("resize", true);
            int i2 = this.f959k;
            if (i2 > 0 && (i = this.f960l) > 0) {
                this.f966a.m1310b(i2, i);
            }
            if (jSONObject.has("saveToAlbum")) {
                this.f963o = jSONObject.optBoolean("saveToAlbum", false);
            }
            mo1255a(EnumC1853l2.CLIP);
            this.f958j = true;
        }
        this.f964p = getIntent().getStringExtra("IMAGE_SOURCE");
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: h */
    public void mo1264h() throws IOException {
        Bitmap bitmapM1318i;
        Uri uriInsert;
        int i;
        String stringExtra = getIntent().getStringExtra("IMAGE_SAVE_PATH");
        String str = System.currentTimeMillis() + ".jpg";
        if (TextUtils.isEmpty(stringExtra)) {
            if (Build.VERSION.SDK_INT >= 29) {
                stringExtra = getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath() + "/DImage/" + str;
            } else {
                stringExtra = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/DImage/" + str;
            }
        }
        String str2 = stringExtra;
        if (TextUtils.isEmpty(str2) || (bitmapM1318i = this.f966a.m1318i()) == null) {
            setResult(0);
            finish();
            return;
        }
        if (this.f965q == -1001) {
            File file = new File(str2);
            if (!file.exists()) {
                finish();
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                Bitmap bitmapM1251a = m1251a(bitmapM1318i);
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                int i2 = this.f961m;
                bitmapM1251a.compress(compressFormat, i2 > 100 ? 100 : i2 < 0 ? 80 : i2, fileOutputStream);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            setResult(-1, new Intent());
            finish();
            return;
        }
        if (this.f958j && !this.f963o) {
            String str3 = getExternalCacheDir().getPath() + "/DImage/" + str;
            File file2 = new File(str3);
            try {
                if (!file2.getParentFile().exists()) {
                    file2.getParentFile().mkdirs();
                }
                if (!file2.exists()) {
                    file2.createNewFile();
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                Bitmap bitmapM1251a2 = m1251a(bitmapM1318i);
                Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.JPEG;
                int i3 = this.f961m;
                bitmapM1251a2.compress(compressFormat2, i3 > 100 ? 100 : i3 < 0 ? 80 : i3, fileOutputStream2);
            } catch (IOException unused) {
                setResult(0);
                finish();
            }
            Intent intent = new Intent();
            intent.putExtra("_id", Integer.MAX_VALUE);
            intent.putExtra("IMAGE_INDEX", getIntent().getIntExtra("IMAGE_INDEX", -1));
            intent.putExtra("PATH", str3);
            setResult(-1, intent);
            finish();
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("mime_type", "image/jpeg");
            contentValues.put("is_pending", (Integer) 0);
            contentValues.put("_display_name", str);
            contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/DImage");
            uriInsert = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            try {
                OutputStream outputStreamOpenOutputStream = getContentResolver().openOutputStream(uriInsert);
                if (this.f958j) {
                    Bitmap bitmapM1251a3 = m1251a(bitmapM1318i);
                    Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.JPEG;
                    int i4 = this.f961m;
                    if (i4 > 100) {
                        i4 = 100;
                    } else if (i4 < 0) {
                        i4 = 80;
                    }
                    bitmapM1251a3.compress(compressFormat3, i4, outputStreamOpenOutputStream);
                } else {
                    bitmapM1318i.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
                }
            } catch (FileNotFoundException unused2) {
            }
        } else {
            File file3 = new File(str2);
            if (!file3.exists()) {
                try {
                    File parentFile = file3.getParentFile();
                    if (parentFile != null && !parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    file3.createNewFile();
                } catch (IOException unused3) {
                }
            }
            try {
                FileOutputStream fileOutputStream3 = new FileOutputStream(file3);
                if (this.f958j) {
                    Bitmap bitmapM1251a4 = m1251a(bitmapM1318i);
                    Bitmap.CompressFormat compressFormat4 = Bitmap.CompressFormat.JPEG;
                    int i5 = this.f961m;
                    if (i5 > 100) {
                        i5 = 100;
                    } else if (i5 < 0) {
                        i5 = 80;
                    }
                    bitmapM1251a4.compress(compressFormat4, i5, fileOutputStream3);
                } else {
                    bitmapM1318i.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream3);
                }
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("_data", str2);
            contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            contentValues2.put("mime_type", "image/jpeg");
            uriInsert = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues2);
        }
        Uri uri = uriInsert;
        Intent intent2 = new Intent();
        Cursor cursorQuery = getContentResolver().query(uri, new String[]{"_display_name", "date_added", "mime_type", "_size", "_data", "_id"}, null, null, null);
        if (cursorQuery != null) {
            cursorQuery.moveToNext();
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
            long j = cursorQuery.getLong(cursorQuery.getColumnIndex("date_added"));
            int i6 = cursorQuery.getInt(cursorQuery.getColumnIndex("mime_type"));
            long j2 = cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
            int i7 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
            String strM1252a = m1252a(string2);
            cursorQuery.close();
            intent2.putExtra("_display_name", string);
            intent2.putExtra("date_added", j);
            intent2.putExtra("mime_type", i6);
            intent2.putExtra("_size", j2);
            intent2.putExtra("_id", i7);
            intent2.putExtra("PARENTPATH", strM1252a);
            i = -1;
            intent2.putExtra("IMAGE_INDEX", getIntent().getIntExtra("IMAGE_INDEX", -1));
            intent2.putExtra("PATH", string2);
        } else {
            i = -1;
        }
        setResult(i, intent2);
        finish();
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: i */
    public void mo1265i() throws IOException {
        this.f966a.m1309b();
        if (this.f958j) {
            mo1264h();
        } else {
            mo1258b(this.f966a.getMode() == EnumC1853l2.CLIP ? 1 : 0);
        }
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: j */
    public void mo1266j() {
        this.f966a.m1317h();
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: k */
    public void mo1267k() {
        this.f966a.m1312c();
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo1268l() {
        super.mo1268l();
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: m */
    public void mo1269m() {
        EnumC1853l2 mode = this.f966a.getMode();
        if (mode == EnumC1853l2.DOODLE) {
            this.f966a.m1319k();
        } else if (mode == EnumC1853l2.MOSAIC) {
            this.f966a.m1320l();
        }
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: n */
    public /* bridge */ /* synthetic */ void mo1270n() {
        super.mo1270n();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a, android.app.Activity
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a, android.view.View.OnClickListener
    public /* bridge */ /* synthetic */ void onClick(View view) {
        super.onClick(view);
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a, android.content.DialogInterface.OnDismissListener
    public /* bridge */ /* synthetic */ void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a, android.content.DialogInterface.OnShowListener
    public /* bridge */ /* synthetic */ void onShow(DialogInterface dialogInterface) {
        super.onShow(dialogInterface);
    }

    @Override // io.dcloud.feature.gallery.imageedit.DialogC1492b.a
    /* renamed from: a */
    public void mo1256a(C1895s2 c1895s2) {
        this.f966a.m1307a(c1895s2);
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo1258b(int i) {
        super.mo1258b(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap mo1259c() throws FileNotFoundException {
        Uri uri;
        AbstractC1814f2 c1793c2;
        FileInputStream fileInputStream;
        InputStream inputStreamOpenInputStream;
        Intent intent = getIntent();
        if (intent == null || (uri = (Uri) intent.getParcelableExtra("IMAGE_URI")) == null) {
            return null;
        }
        if (!TextUtils.isEmpty(uri.getPath())) {
            String scheme = uri.getScheme();
            scheme.getClass();
            c1793c2 = !scheme.equals("file") ? !scheme.equals(UriUtil.LOCAL_ASSET_SCHEME) ? null : new C1793c2(this, uri) : new C1821g2(uri);
        }
        if (c1793c2 == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 1;
        options.inJustDecodeBounds = true;
        c1793c2.mo1807a(options);
        int i = options.outWidth;
        if (i > 1024) {
            options.inSampleSize = AbstractC1901t2.m2710a(Math.round((i * 1.0f) / 1024.0f));
        }
        int i2 = options.outHeight;
        if (i2 > 1024) {
            options.inSampleSize = Math.max(options.inSampleSize, AbstractC1901t2.m2710a(Math.round((i2 * 1.0f) / 1024.0f)));
        }
        options.inJustDecodeBounds = false;
        Bitmap bitmapMo1807a = c1793c2.mo1807a(options);
        if (bitmapMo1807a != null) {
            return bitmapMo1807a;
        }
        int intExtra = getIntent().getIntExtra("IMAGE_MEDIA_ID", -1);
        if (intExtra == -1) {
            return null;
        }
        if (intExtra == -1001) {
            try {
                fileInputStream = new FileInputStream(new File(uri.getPath()));
            } catch (FileNotFoundException unused) {
                fileInputStream = null;
            }
            if (fileInputStream == null) {
                return null;
            }
            return BitmapFactory.decodeStream(fileInputStream, null, options);
        }
        try {
            inputStreamOpenInputStream = getContentResolver().openInputStream(ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, intExtra));
        } catch (FileNotFoundException unused2) {
            inputStreamOpenInputStream = null;
        }
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        return AbstractC1777a0.m1668a(inputStreamOpenInputStream, options);
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: a */
    public void mo1255a(EnumC1853l2 enumC1853l2) {
        if (this.f966a.getMode() == enumC1853l2) {
            enumC1853l2 = EnumC1853l2.NONE;
        }
        this.f966a.setMode(enumC1853l2);
        mo1270n();
        if (enumC1853l2 == EnumC1853l2.CLIP) {
            mo1258b(1);
        }
    }

    /* renamed from: a */
    private Bitmap m1251a(Bitmap bitmap) {
        if (!this.f962n || this.f960l <= 0 || this.f959k <= 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(this.f959k / bitmap.getWidth(), this.f960l / bitmap.getHeight());
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
    }

    @Override // io.dcloud.feature.gallery.imageedit.AbstractActivityC1491a
    /* renamed from: a */
    public void mo1254a(int i) {
        this.f966a.setPenColor(i);
    }

    /* renamed from: a */
    public String m1252a(String str) {
        return str.split("/")[r2.length - 2];
    }
}
