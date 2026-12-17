package com.jaberehtesham.calculatorpro;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.graphics.Color;
public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle savedInstanceState) {
  super.onCreate(savedInstanceState);
  getWindow().setStatusBarColor(Color.rgb(23,43,85));
  getWindow().setNavigationBarColor(Color.rgb(23,43,85));
  web=new WebView(this); web.setBackgroundColor(Color.rgb(249,234,243));
  WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
  s.setDatabaseEnabled(true); s.setLoadsImagesAutomatically(true); s.setAllowFileAccess(true);
  s.setAllowContentAccess(true); s.setMediaPlaybackRequiresUserGesture(true);
  web.setWebViewClient(new WebViewClient()); setContentView(web);
  web.loadUrl("file:///android_asset/index.html");
 }
 @Override public void onBackPressed(){if(web!=null&&web.canGoBack())web.goBack();else super.onBackPressed();}
}