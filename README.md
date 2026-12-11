# EyeSense Keyboard

![CI](https://github.com/polrubiano/eyesense-keyboard/actions/workflows/ci.yml/badge.svg)
![License: MIT](https://img.shields.io/badge/license-MIT-green)

A hexagonal on-screen keyboard designed for **eye tracking**, built with **Jetpack Compose**.

## The idea

When you type with your eyes, every key is a journey. This keyboard puts the most frequent letter at an **optical centre** and arranges the next most frequent ones in concentric rings around it, so the gaze travels as little as possible.

The honeycomb has 29 cells. The four function keys in the corners use the cells left over beside the honeycomb, so the hexagonal pattern continues up to the screen edge. After the letters are placed, the remaining cells of the bottom row merge into the space bar. Every measurement derives from a single value, the hexagon size, which is fitted to the available space.

## Why a rewrite

The keyboard comes from [EyeSense](https://github.com/polrubiano/eyesense), where it was built with XML views. This repository is an **open, standalone rewrite of that keyboard** in Jetpack Compose. The idea is the same, but it is simpler and easier to change and to scale.

| | EyeSense (XML) | EyeSense Keyboard (Compose) |
|---|---|---|
| Layout | `ConstraintLayout` with 30 percentage guidelines | Computed from a few parameters (rings, rows) |
| Honeycomb | Approximated: rows don't nest | True hexagonal grid |
| Touch areas | Rectangles that overlap between rows | Exact honeycomb shapes, including keys that span several cells |
| Changing the layout | Edit guidelines and constraints by hand | Change a parameter |
| Reuse | Tied to this keyboard | Generic panel for any content |

## Features

- **Typing:** letters, space, delete a character and clear the whole text.
- **Emotions:** a corner key opens an emotion menu on the keyboard itself (happy, angry, sad).
- **Speak:** stores the message tagged with the chosen emotion and clears the field. Text-to-speech isn't wired up yet.
- **Layouts:** Spanish and English, each ordered by its own letter frequency. The choice is saved between sessions.
- **Appearance:** dark theme, dynamic colour, and medium or high contrast.

## Highlights

- **Generic hex panel component:** it doesn't depend on what the keys show. It uses a slot API with a scope in the style of `BoxScope`.
- **Exact touch zones:** a tap is resolved by calculation (pixel → hexagon), not by overlapping rectangles. The same function can take a gaze point.
- **Pure-Kotlin geometry:** coordinates, layout and hit testing don't depend on Compose.
- **Keys made of cells:** any group of cells becomes one shape: joined, clipped to the panel, inset for the gap and rounded. It still behaves like any other Compose `Shape`.
- **Compiler-guided functions:** every `when` over key actions is exhaustive. Adding a new function breaks the build in every place that has to handle it.

## Tech

Kotlin · Jetpack Compose · Material 3 · Navigation 3 · Hilt · DataStore · GitHub Actions

## References

- [EyeSense](https://github.com/polrubiano/eyesense)
- [Hexagonal Grids, Red Blob Games](https://www.redblobgames.com/grids/hexagons/)

## License

[MIT](LICENSE)
