read -p "Введите ссылку на VCS: " DOMAIN_NAME
read -p "введите название проекта: " projname
read -p "введите имя пользователя(будьте готовы ввести данные в Git Credentials или добавить API ключ для Git): " USER_NAME

git init
git branch -M master
git remote add origin https://"$DOMAIN_NAME"/"$USER_NAME"/"$projname".git
git push -u origin master
