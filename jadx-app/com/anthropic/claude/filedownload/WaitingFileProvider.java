package com.anthropic.claude.filedownload;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import h34.fq;
import h34.j1;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import p52.t;
import p70.q;

/* JADX INFO: loaded from: classes.dex */
public final class WaitingFileProvider extends p5.d {
    @Override // p5.d, android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        ConcurrentHashMap concurrentHashMap = fq.H;
        fq fqVarD = j1.D(uri);
        if (fqVarD == null || fqVarD.D()) {
            return super.openFile(uri, str);
        }
        throw new FileNotFoundException();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    @Override // p5.d, android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) throws IOException {
        Object objC;
        ConcurrentHashMap concurrentHashMap = fq.H;
        fq fqVarD = j1.D(uri);
        if (fqVarD == null) {
            Cursor cursorQuery = super.query(uri, strArr, str, strArr2, str2);
            cursorQuery.getClass();
            return cursorQuery;
        }
        if (strArr != null) {
            objC = t.B9(strArr, "_size") ? fqVarD.C() : null;
        }
        Boolean boolB = fqVarD.B();
        Cursor cursorQuery2 = super.query(uri, strArr, str, strArr2, str2);
        cursorQuery2.getClass();
        if (q.H(boolB, Boolean.TRUE)) {
            return cursorQuery2;
        }
        MatrixCursor matrixCursor = new MatrixCursor(cursorQuery2.getColumnNames());
        if (boolB == null) {
            try {
                if (cursorQuery2.moveToFirst()) {
                    String[] columnNames = cursorQuery2.getColumnNames();
                    columnNames.getClass();
                    ArrayList arrayList = new ArrayList(columnNames.length);
                    int length = columnNames.length;
                    int i = 0;
                    int i24 = 0;
                    while (i < length) {
                        int i39 = i24 + 1;
                        Object string = objC;
                        if (!q.H(columnNames[i], "_size")) {
                            string = cursorQuery2.getString(i24);
                        }
                        arrayList.add(string);
                        i++;
                        i24 = i39;
                    }
                    matrixCursor.addRow(arrayList);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    p65.b.B(cursorQuery2, th);
                    throw th2;
                }
            }
        }
        cursorQuery2.close();
        return matrixCursor;
    }
}
