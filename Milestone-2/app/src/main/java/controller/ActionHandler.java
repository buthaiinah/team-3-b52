package controller;
/** Shared UI action boundary: show outcome and refresh all screens. */
@FunctionalInterface
interface ActionHandler { void run(Runnable operation, String successMessage); }
