"use client";
import React, { useState, useEffect } from 'react';
import { 
  ShieldCheck, AlertTriangle, Activity, 
  UploadCloud, Brain, Thermometer, 
  Heart, ChevronRight, Zap 
} from 'lucide-react';

export default function AuraMeshDashboard() {
  const [image, setImage] = useState<File | null>(null);
  const [imagePreview, setImagePreview] = useState<string | null>(null);
  const [loading, setLoading] = useState(false);
  const [result, setResult] = useState<any>(null);
  const [sliderPos, setSliderPos] = useState(50);

  const NGROK_URL = "https://integumentary-rebecca-demagnetisable.ngrok-free.dev"; 

  const handleImageChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    if (e.target.files && e.target.files[0]) {
      setImage(e.target.files[0]);
      setImagePreview(URL.createObjectURL(e.target.files[0]));
    }
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!image) return;
    setLoading(true);
    const formData = new FormData();
    formData.append("chart_image", image);
    const fakeAudioBlob = new Blob(["fake-audio"], { type: "audio/wav" });
    formData.append("breath_audio", fakeAudioBlob, "audio.wav");

    try {
      const res = await fetch(`${NGROK_URL}/api/analyze`, { method: "POST", body: formData });
      const data = await res.json();
      setResult(data);
    } catch (error) {
      console.error("Connection Error:", error);
    }
    setLoading(false);
  };

  const isCritical = result?.status === "CRITICAL";

  return (
    <div className="min-h-screen bg-[#050508] text-slate-200 p-4 md:p-8 font-sans selection:bg-cyan-500/30">
      <div className="max-w-7xl mx-auto space-y-8">
        
        {/* 1. DYNAMIC STATUS BANNER  */}
        <div className={`relative overflow-hidden p-8 rounded-3xl border-2 transition-all duration-700 shadow-2xl ${
          isCritical 
            ? "bg-red-950/40 border-red-500 shadow-red-500/20 animate-pulse" 
            : result 
              ? "bg-emerald-950/40 border-emerald-500 shadow-emerald-500/20"
              : "bg-white/5 border-white/10 backdrop-blur-xl"
        }`}>
          <div className="relative z-10 flex flex-col md:flex-row items-center gap-6">
            <div className={`p-4 rounded-2xl ${isCritical ? "bg-red-500/20" : "bg-emerald-500/20"}`}>
              {isCritical ? <AlertTriangle className="w-12 h-12 text-red-500" /> : <ShieldCheck className="w-12 h-12 text-emerald-500" />}
            </div>
            <div className="text-center md:text-left">
              <h1 className={`text-3xl font-black tracking-tighter uppercase mb-1 ${isCritical ? "text-red-500" : result ? "text-emerald-400" : "text-slate-400"}`}>
                {isCritical ? "CRITICAL: GOLDEN HOUR PROTOCOL" : result ? "STABLE: ROUTINE MONITORING" : "AURA-MESH: MULTIMODAL SENTINEL"}
              </h1>
              <p className={`text-lg font-medium ${isCritical ? "text-red-200" : "text-slate-400"}`}>
                {result?.agent_action || "Deploy multimodal AI to detect longitudinal sepsis progression."}
              </p>
            </div>
          </div>
        </div>

        <div className="grid grid-cols-1 lg:grid-cols-12 gap-8">
          
          {/* LEFT COLUMN: INPUT & TRENDS */}
          <div className="lg:col-span-5 space-y-8">
            
            {/* 2. VISION-TO-VITALS INPUT [cite: 12, 14] */}
            <section className="bg-white/5 backdrop-blur-md border border-white/10 p-6 rounded-3xl shadow-xl">
              <div className="flex items-center gap-2 mb-6">
                <Brain className="w-5 h-5 text-cyan-400" />
                <h2 className="text-xs font-bold tracking-[0.2em] uppercase text-slate-500">Multimodal Input Node</h2>
              </div>
              <form onSubmit={handleSubmit} className="space-y-4">
                <div className="group relative border-2 border-dashed border-slate-700 rounded-2xl p-8 text-center hover:border-cyan-500/50 transition-all cursor-pointer overflow-hidden bg-slate-900/40">
                  <input type="file" accept="image/*" onChange={handleImageChange} className="absolute inset-0 w-full h-full opacity-0 cursor-pointer z-10" />
                  {imagePreview ? (
                    <img src={imagePreview} alt="Input" className="mx-auto max-h-56 rounded-xl object-contain shadow-2xl" />
                  ) : (
                    <div className="space-y-4">
                      <div className="w-16 h-16 bg-slate-800 rounded-full flex items-center justify-center mx-auto group-hover:bg-cyan-500/10 transition-colors">
                        <UploadCloud className="w-8 h-8 text-slate-500 group-hover:text-cyan-400" />
                      </div>
                      <p className="text-slate-500 font-medium">Upload Chart or Radiological Scan</p>
                    </div>
                  )}
                </div>
                <button type="submit" disabled={loading || !image} className="w-full py-5 bg-cyan-600 hover:bg-cyan-500 disabled:bg-slate-800 text-black font-black uppercase tracking-widest rounded-2xl transition-all shadow-[0_0_20px_rgba(6,182,212,0.3)]">
                  {loading ? "Agentic Orchestration in Progress..." : "Run Sentinel Workflow"}
                </button>
              </form>
            </section>

            {/* 3. LONGITUDINAL TREND LINE [cite: 38, 40] */}
            <section className="bg-white/5 backdrop-blur-md border border-white/10 p-6 rounded-3xl">
              <div className="flex justify-between items-center mb-6">
                <h2 className="text-xs font-bold tracking-[0.2em] uppercase text-slate-500 italic">Longitudinal Sepsis Tracker (24h)</h2>
                <div className="flex items-center gap-2">
                   <div className="w-2 h-2 rounded-full bg-red-500 animate-ping" />
                   <span className="text-[10px] font-bold text-red-500 uppercase">Live Telemetry</span>
                </div>
              </div>
              <div className="h-40 w-full relative bg-slate-900/50 rounded-xl overflow-hidden border border-white/5">
                {/* Simulated trend line with SVG */}
                <svg className="absolute inset-0 w-full h-full" preserveAspectRatio="none">
                  <path d="M0 80 Q 50 70, 100 85 T 200 60 T 300 90 T 400 30" fill="none" stroke={isCritical ? "#ef4444" : "#06b6d4"} strokeWidth="3" className="drop-shadow-lg" />
                  <path d="M0 80 Q 50 70, 100 85 T 200 60 T 300 90 T 400 30 V 160 H 0 Z" fill={isCritical ? "url(#gradRed)" : "url(#gradBlue)"} opacity="0.2" />
                  <defs>
                    <linearGradient id="gradBlue" x1="0%" y1="0%" x2="0%" y2="100%"><stop offset="0%" stopColor="#06b6d4" /><stop offset="100%" stopColor="transparent" /></linearGradient>
                    <linearGradient id="gradRed" x1="0%" y1="0%" x2="0%" y2="100%"><stop offset="0%" stopColor="#ef4444" /><stop offset="100%" stopColor="transparent" /></linearGradient>
                  </defs>
                </svg>
                <div className="absolute top-4 right-4 text-[10px] font-mono text-slate-500">THRESHOLD: 22 BPM</div>
              </div>
            </section>
          </div>

          {/* RIGHT COLUMN: AI REASONING & DISCREPANCY */}
          <div className="lg:col-span-7 space-y-8">
            
            {/* 4. VISION-TO-VITALS VALIDATION MATRIX [cite: 13, 22] */}
            <section className="bg-white/5 border border-white/10 rounded-3xl overflow-hidden shadow-2xl">
              <div className="grid grid-cols-2">
                <div className="p-6 border-r border-white/10 bg-slate-900/20">
                   <h3 className="text-[10px] font-black uppercase text-slate-500 mb-4 tracking-tighter">Raw Multimodal Input</h3>
                   <div className="aspect-square bg-black/40 rounded-xl border border-white/5 flex items-center justify-center text-slate-700 text-xs italic">
                     {imagePreview ? <img src={imagePreview} className="w-full h-full object-cover opacity-50" /> : "[ Sensor Offline ]"}
                   </div>
                </div>
                <div className="p-6 bg-cyan-950/10">
                   <h3 className="text-[10px] font-black uppercase text-cyan-500/70 mb-4 tracking-tighter">AI Structured Extraction</h3>
                   <div className="space-y-4">
                      {['Heart Rate', 'Blood Pressure', 'Temp'].map((label, idx) => (
                        <div key={idx} className="flex justify-between items-center p-3 bg-white/5 rounded-xl border border-white/5">
                           <span className="text-[10px] font-bold text-slate-500 uppercase">{label}</span>
                           <div className="flex items-center gap-2">
                              <span className="text-cyan-400 font-mono text-xs">--</span>
                              <span className="px-1.5 py-0.5 rounded-sm bg-cyan-500/10 text-cyan-400 text-[8px] font-bold border border-cyan-500/20 uppercase">Conf: 98%</span>
                           </div>
                        </div>
                      ))}
                   </div>
                </div>
              </div>
            </section>

            {/* 5. LONGITUDINAL DISCREPANCY SLIDER [cite: 24, 25] */}
            <section className="bg-white/5 backdrop-blur-md border border-white/10 p-6 rounded-3xl">
              <h2 className="text-xs font-bold tracking-[0.2em] uppercase text-slate-500 mb-6 italic italic">Cross-Temporal Radiographic Comparison</h2>
              <div className="relative aspect-video bg-black rounded-2xl border border-white/5 overflow-hidden group">
                {/* Today View (Underneath) */}
                <div className="absolute inset-0 bg-slate-900 flex items-center justify-center">
                  <img src="https://via.placeholder.com/800x450/111/fff?text=TODAY:+RADIOGRAPHIC+EDEMA" className="w-full h-full object-cover" />
                  <div className="absolute inset-0 bg-red-500/20 mix-blend-overlay" /> {/* AI Heatmap Overlay [cite: 26] */}
                </div>
                {/* Yesterday View (The Wipe) */}
                <div className="absolute inset-0 bg-slate-800" style={{ width: `${sliderPos}%` }}>
                   <img src="https://via.placeholder.com/800x450/222/ccc?text=BASELINE:+CLEAR+LUNG+FIELDS" className="w-[100vw] max-w-none h-full object-cover" />
                </div>
                {/* Slider Handle [cite: 25] */}
                <input type="range" min="0" max="100" value={sliderPos} onChange={(e) => setSliderPos(parseInt(e.target.value))} className="absolute inset-0 w-full h-full opacity-0 cursor-ew-resize z-20" />
                <div className="absolute top-0 bottom-0 w-1 bg-cyan-500 shadow-[0_0_15px_rgba(6,182,212,0.8)] z-10" style={{ left: `${sliderPos}%` }}>
                  <div className="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-8 h-8 bg-cyan-500 rounded-full flex items-center justify-center shadow-xl">
                    <Zap className="w-4 h-4 text-black" />
                  </div>
                </div>
                <div className="absolute top-4 left-4 text-[10px] font-bold bg-black/60 px-2 py-1 rounded border border-white/10 uppercase tracking-tighter">Baseline (24h ago)</div>
                <div className="absolute top-4 right-4 text-[10px] font-bold bg-red-500/60 px-2 py-1 rounded border border-white/10 uppercase tracking-tighter">Current Telemetry</div>
              </div>
            </section>

          </div>
        </div>
      </div>
    </div>
  );
}