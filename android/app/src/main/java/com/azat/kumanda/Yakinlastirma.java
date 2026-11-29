package com.azat.kumanda;

import android.webkit.WebSettings;
import android.webkit.WebView;

/* (2026-11-29, kullanıcı: "Bütün APK dosyalarında ekranın iki parmakla yakınlaştırılıp uzaklaştırılabilmesi gibi bir sorun var,
   bunu engelle"). İki katman:
   1) WebView ayarları: yakınlaştırma desteği ve yerleşik yakınlaştırma (iki parmak hareketi dahil) kapalı.
   2) Sayfa: viewport'a maximum-scale=1, user-scalable=no yazılır; sayfanın kendi dokunma ayarı serbestse (auto/manipulation)
      html'e "touch-action: pan-x pan-y" eklenir (kaydırma çalışır, iki parmakla yakınlaştırma çalışmaz). Oyunların kendi
      dokunma ayarına (ör. touch-action:none) dokunulmaz; çok parmaklı oyun kontrolleri etkilenmez. */
final class Yakinlastirma {
    private Yakinlastirma() { }

    static final String JS = "(function(){try{"
        + "var m=document.querySelector('meta[name=viewport]');"
        + "if(!m){m=document.createElement('meta');m.name='viewport';(document.head||document.documentElement).appendChild(m);}"
        + "var c=(m.getAttribute('content')||'width=device-width,initial-scale=1').replace(/,?\\s*(maximum-scale|minimum-scale|user-scalable)\\s*=\\s*[^,]*/gi,'');"
        + "var y=c+',maximum-scale=1,minimum-scale=1,user-scalable=no';if(m.getAttribute('content')!==y)m.setAttribute('content',y);"
        + "if(!document.getElementById('__yakinlastirmaYok')){var t=getComputedStyle(document.documentElement).touchAction;"
        + "if(!t||t==='auto'||t==='manipulation'){var s=document.createElement('style');s.id='__yakinlastirmaYok';"
        + "s.textContent='html{touch-action:pan-x pan-y}';(document.head||document.documentElement).appendChild(s);}}"
        + "if(!window.__yakinlastirmaDinle){window.__yakinlastirmaDinle=1;document.addEventListener('gesturestart',function(e){e.preventDefault();},{passive:false});}"
        + "}catch(e){}})()";

    static void kur(WebView w) {
        WebSettings s = w.getSettings();
        s.setSupportZoom(false);
        s.setBuiltInZoomControls(false);
        s.setDisplayZoomControls(false);
    }

    static void engelle(WebView v) {
        try { v.evaluateJavascript(JS, null); } catch (Exception ignored) { }
    }
}
