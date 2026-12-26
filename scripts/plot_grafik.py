import csv
import matplotlib.pyplot as plt
import matplotlib.ticker as ticker

plt.rcParams["font.sans-serif"] = ["Segoe UI", "Arial", "DejaVu Sans"]
plt.rcParams["axes.edgecolor"] = "#CBD5E1"
plt.rcParams["axes.linewidth"] = 0.8

SIZES = [100, 1000, 5000, 10000]
COLORS = {
    "Bubble Sort": "#1D4ED8",
    "Quick Sort": "#EA580C",
    "Linear Search": "#0F766E",
    "Interpolation Search": "#D97706",
}


def load_sort_csv(path):
    rows = []
    with open(path, newline="", encoding="utf-8") as f:
        for r in csv.DictReader(f):
            rows.append({
                "algo": r["Algoritma"].strip(),
                "n": int(r["Ukuran"]),
                "cond": r["Kondisi"].strip(),
                "time_ns": float(r["RataRataWaktuNs"]),
                "comp": int(r["Perbandingan"]),
            })
    return rows


def load_search_csv(path):
    rows = []
    with open(path, newline="", encoding="utf-8") as f:
        for r in csv.DictReader(f):
            rows.append({
                "algo": r["Algoritma"].strip(),
                "n": int(r["Ukuran"]),
                "pos": r["PosisiTarget"].strip(),
                "time_ns": float(r["RataRataWaktuNs"]),
                "comp": int(r["Perbandingan"]),
            })
    return rows


def style_ax(ax, title, ylabel, use_log=False, y_max_val=None, n_bins=5):
    ax.set_title(title, fontsize=12, fontweight="bold", pad=12, color="#0F172A", loc="left")
    ax.set_xlabel("Ukuran Data (elemen)", fontsize=10, labelpad=10, color="#334155")
    ax.set_ylabel(ylabel, fontsize=10, labelpad=8, color="#334155")
    ax.set_xticks(SIZES)
    ax.set_xticklabels(["100", "1.000", "5.000", "10.000"], fontsize=9.5)
    ax.tick_params(axis="y", labelsize=9.5, colors="#334155")
    ax.spines["top"].set_visible(False)
    ax.spines["right"].set_visible(False)
    ax.grid(True, linestyle="--", linewidth=0.6, alpha=0.45, color="#94A3B8")

    if use_log:
        ax.set_yscale("log")
    else:
        top = (y_max_val if y_max_val is not None else ax.get_ylim()[1]) * 1.12
        ax.set_ylim(bottom=0, top=top)
        ax.yaxis.set_major_locator(ticker.MaxNLocator(nbins=n_bins, min_n_ticks=4))
        ax.yaxis.set_major_formatter(ticker.FuncFormatter(lambda x, _: f"{x:,.0f}".replace(",", ".")))


def plot_series(ax, x, y, label, color, marker, fmt_label, xytext, ha="right", use_arrow=False):
    ax.plot(x, y, marker=marker, markersize=6.5, linewidth=2.2, label=label, color=color, zorder=3)
    arrowprops = (
        dict(arrowstyle="-", color=color, lw=0.8, alpha=0.75, shrinkA=0, shrinkB=4)
        if use_arrow
        else None
    )
    ax.annotate(
        fmt_label(y[-1]),
        xy=(x[-1], y[-1]),
        xytext=xytext,
        textcoords="offset points",
        ha=ha,
        va="center",
        fontsize=8.8,
        fontweight="semibold",
        color=color,
        arrowprops=arrowprops,
        bbox=dict(boxstyle="round,pad=0.18", facecolor="white", edgecolor="none", alpha=0.85),
        zorder=4,
    )


def build_charts(sort_rows, search_rows, use_log=False, prefix=""):
    fig, axes = plt.subplots(2, 2, figsize=(16, 11), constrained_layout=True)
    fig.set_constrained_layout_pads(w_pad=0.35, h_pad=0.45, wspace=0.16, hspace=0.22)

    mode_note = " — Skala Log" if use_log else ""
    fig.suptitle(
        f"Kelompok 4 — Studi Kasus Tiket Transportasi (Rata-rata 5x){mode_note}",
        fontsize=15.5,
        fontweight="bold",
        color="#0F172A",
    )

    # 1. Waktu Sorting (Random)
    ax = axes[0, 0]
    y_b = [next(r["time_ns"] for r in sort_rows if r["algo"] == "Bubble Sort" and r["n"] == n and r["cond"] == "Random") / 1e6 for n in SIZES]
    y_q = [next(r["time_ns"] for r in sort_rows if r["algo"] == "Quick Sort" and r["n"] == n and r["cond"] == "Random") / 1e6 for n in SIZES]
    plot_series(ax, SIZES, y_b, "Bubble Sort", COLORS["Bubble Sort"], "o", lambda v: f"{v:.2f} ms", xytext=(-8, 14), use_arrow=True)
    plot_series(ax, SIZES, y_q, "Quick Sort", COLORS["Quick Sort"], "s", lambda v: f"{v:.2f} ms", xytext=(-8, 16 if use_log else 18), use_arrow=True)
    style_ax(ax, "1. Waktu Eksekusi Sorting (Random)", "Rata-rata Waktu (ms)", use_log, y_max_val=max(y_b + y_q))
    ax.legend(frameon=True, facecolor="white", edgecolor="#E2E8F0", fontsize=9.5, loc="upper left")

    # 2. Perbandingan Sorting (Random)
    ax = axes[0, 1]
    c_b = [next(r["comp"] for r in sort_rows if r["algo"] == "Bubble Sort" and r["n"] == n and r["cond"] == "Random") for n in SIZES]
    c_q = [next(r["comp"] for r in sort_rows if r["algo"] == "Quick Sort" and r["n"] == n and r["cond"] == "Random") for n in SIZES]
    plot_series(ax, SIZES, c_b, "Bubble Sort", COLORS["Bubble Sort"], "o", lambda v: f"{int(v):,}".replace(",", "."), xytext=(-8, 14), use_arrow=True)
    plot_series(ax, SIZES, c_q, "Quick Sort", COLORS["Quick Sort"], "s", lambda v: f"{int(v):,}".replace(",", "."), xytext=(-8, 16 if use_log else 18), use_arrow=True)
    style_ax(ax, "2. Jumlah Perbandingan Sorting (Random)", "Jumlah Perbandingan", use_log, y_max_val=max(c_b + c_q))
    ax.legend(frameon=True, facecolor="white", edgecolor="#E2E8F0", fontsize=9.5, loc="upper left")

    # 3. Rata-rata Waktu Searching
    ax = axes[1, 0]
    t_l = [(sum(r["time_ns"] for r in search_rows if r["algo"] == "Linear Search" and r["n"] == n) / len([r for r in search_rows if r["algo"] == "Linear Search" and r["n"] == n])) / 1e3 for n in SIZES]
    t_i = [(sum(r["time_ns"] for r in search_rows if r["algo"] == "Interpolation Search" and r["n"] == n) / len([r for r in search_rows if r["algo"] == "Interpolation Search" and r["n"] == n])) / 1e3 for n in SIZES]
    plot_series(ax, SIZES, t_l, "Linear Search", COLORS["Linear Search"], "o", lambda v: f"{v:.1f} µs", xytext=(-14, 22), use_arrow=True)
    plot_series(ax, SIZES, t_i, "Interpolation Search", COLORS["Interpolation Search"], "s", lambda v: f"{v:.1f} µs", xytext=(-6, 18 if use_log else 22), use_arrow=True)
    style_ax(ax, "3. Rata-rata Waktu Eksekusi Searching", "Rata-rata Waktu (µs)", use_log, y_max_val=max(t_l + t_i), n_bins=6)
    ax.legend(frameon=True, facecolor="white", edgecolor="#E2E8F0", fontsize=9.5, loc="upper left")

    # 4. Rata-rata Perbandingan Searching
    ax = axes[1, 1]
    p_l = [sum(r["comp"] for r in search_rows if r["algo"] == "Linear Search" and r["n"] == n) / len([r for r in search_rows if r["algo"] == "Linear Search" and r["n"] == n]) for n in SIZES]
    p_i = [sum(r["comp"] for r in search_rows if r["algo"] == "Interpolation Search" and r["n"] == n) / len([r for r in search_rows if r["algo"] == "Interpolation Search" and r["n"] == n]) for n in SIZES]
    plot_series(ax, SIZES, p_l, "Linear Search", COLORS["Linear Search"], "o", lambda v: f"{v:,.1f}".replace(",", "."), xytext=(-8, 16), use_arrow=True)
    plot_series(ax, SIZES, p_i, "Interpolation Search", COLORS["Interpolation Search"], "s", lambda v: f"{v:,.1f}".replace(",", "."), xytext=(-6, 18 if use_log else 22), use_arrow=True)
    style_ax(ax, "4. Rata-rata Jumlah Perbandingan Searching", "Jumlah Perbandingan", use_log, y_max_val=max(p_l + p_i), n_bins=6)
    ax.legend(frameon=True, facecolor="white", edgecolor="#E2E8F0", fontsize=9.5, loc="upper left")

    out_name = f"{prefix}grafik_perbandingan_kelompok4.png"
    fig.savefig(out_name, dpi=300, bbox_inches="tight")
    plt.close(fig)


if __name__ == "__main__":
    s_rows = load_sort_csv("hasil_sorting_kelompok4.csv")
    q_rows = load_search_csv("hasil_searching_kelompok4.csv")
    build_charts(s_rows, q_rows, use_log=False, prefix="")
    build_charts(s_rows, q_rows, use_log=True, prefix="log_")
    print("Selesai! Cek grafik_perbandingan_kelompok4.png dan log_grafik_perbandingan_kelompok4.png")