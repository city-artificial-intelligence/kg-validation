import os


repo_path = "/home/valentina/git-repos/data-repos/diso";

onto_classifications = list();

for item in os.listdir(repo_path):
    print(item)