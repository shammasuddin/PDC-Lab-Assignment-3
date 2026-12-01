#!/bin/bash
# PDC Lab - Assignment 3, Question 2
# Linux equivalents: these scripts read the machines file and use SSH.
export MPJ_HOME=${MPJ_HOME:-$HOME/mpj-v0_44}
export PATH=$MPJ_HOME/bin:$PATH

case "$1" in
  boot)   mpjboot   machines ;;   # start daemons on every listed node
  status) mpjstatus machines ;;   # report daemon state per node
  clean)  mpjclean  machines ;;   # kill stray MPJ processes on nodes
  halt)   mpjhalt   machines ;;   # stop all daemons
  run)    mpjrun.sh -np 4 -dev niodev -machinesfile machines \
              -Xmx1024m PingPong arg1 arg2 ;;
  *) echo "Usage: $0 {boot|status|clean|halt|run}" ;;
esac
