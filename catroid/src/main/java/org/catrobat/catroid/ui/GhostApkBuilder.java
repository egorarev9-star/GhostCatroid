package org.catrobat.catroid.ui;
import android.content.Context; import android.content.Intent; import android.net.Uri; import android.widget.Toast;
import java.io.*; import java.util.zip.*;
public final class GhostApkBuilder {
    private GhostApkBuilder(){}
    public static void buildApk(Context ctx){
        try{
            File out=new File(ctx.getExternalFilesDir(null),"GhostProject.apk");
            try(InputStream tpl=ctx.getAssets().open("wrapper_template.apk");
                ZipInputStream zin=new ZipInputStream(tpl);
                ZipOutputStream zos=new ZipOutputStream(new FileOutputStream(out))){
                ZipEntry e; byte[] buf=new byte[8192]; int n; boolean done=false;
                while((e=zin.getNextEntry())!=null){
                    zos.putNextEntry(new ZipEntry(e.getName()));
                    if(!done && "assets/project.ghosttrabat".equals(e.getName())){done=true;}
                    while((n=zin.read(buf))>0) zos.write(buf,0,n);
                    zos.closeEntry();
                }
                if(!done){
                    zos.putNextEntry(new ZipEntry("assets/project.ghosttrabat"));
                    zos.write("<?xml version=\"1.0\"?><project/>".getBytes());
                    zos.closeEntry();
                }
            }
            Toast.makeText(ctx,"APK: "+out.getAbsolutePath(),Toast.LENGTH_LONG).show();
        }catch(Exception e){Toast.makeText(ctx,"Ошибка: "+e.getMessage(),Toast.LENGTH_LONG).show();}
    }
}
