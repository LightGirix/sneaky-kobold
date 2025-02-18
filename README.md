### :bangbang: IMPORTANT: Refer to [this instruction](https://github.com/LightGirix/sneaky-kobold-project-setup) before initializing the project in your local EclipseIDE client!

Oh, and you may want to set your local project name to `SneakyKobold` tho.

### How to initialize this project

1. Clone this repository into the folder that you're using as workspace for EclipseIDE

> git clone https://github.com/2110215-ProgMeth/cedt-project-2024-2-n-and-his-backup.git \<your-project-folder\>

*If you don't specify the project folder, it will create a new folder in your current directory with the same name as this repository*

2. Use this command to fetch all branches

> git fetch --all

3. Checkout to `develop` branch and start from there

> git checkout develop

### What does each branch do
- main: for the full-release of the game
- develop: for developing new features, we will work on here for most of the time
- bugfix: for fixing found bugs during development or/and after release

When the game is not completed as a version, use `develop` branch. Then when it is completed, merge to `main`. <br>

If there a bug in `develop` please do this line-by-line:  

> git checkout bugfix <br>
> git pull origin develop

Then when you're done:  

> git checkout develop <br>
> git merge bugfix <br>
> git pull origin develop

[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/D4i2WPJL)
