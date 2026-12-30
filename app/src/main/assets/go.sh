#!/data/data/com.termux/files/usr/bin/bash
pkill -9 -f termux-x11 2>/dev/null
pkill -9 -f "proot-distro login archlinux" 2>/dev/null
termux-x11 :0 >/dev/null 2>&1 &
sleep 2
am start --user 0 -n com.termux.x11/com.termux.x11.MainActivity
sleep 1
proot-distro login archlinux --shared-tmp -- bash -lc 'export DISPLAY=:0; exec i3'
