read -p "Введите ссылку на VCS: " DOMAIN_NAME
read -p "введите название проекта: " projname
read -p "введите имя пользователя(будьте готовы ввести данные в Git Credentials или добавить API ключ для Git): " USER_NAME

git init
git lfs install
git lfs track '*.json'
git add . && git commit -m "added git lfs support"
find . -type f -name '*.json' | cut -c3- | xargs -d'\n' -L500 git-lfs migrate import --no-rewrite
git branch -M master
git remote add origin https://"$DOMAIN_NAME"/"$USER_NAME"/"$projname".git
git push -u origin master
