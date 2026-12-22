#!/usr/bin/env python3
import os
import json
import copy


#repo_path = "/home/valentina/git-repos/data-repos/diso_onto_only";
repo_path = "/home/valentina/git-repos/data-repos/mini_diso";
onto_classifications = ["agentic", "ambient-intelligence","mid-level","risk-management",
                        "digital-twins", "robotics", "smart-environments", "information-exchange", "upper-level",
                        "cyber-security","situation-awareness","context-awareness", "information-security"]
count_non_onto_dirs = 0;
for item in os.listdir(repo_path):
  full_path = os.path.join(repo_path,item)
  if os.path.isdir(full_path) and item not in onto_classifications:
    count_non_onto_dirs = count_non_onto_dirs +1
    print(item)

print(f"There are {len(onto_classifications)} ontology categories in DISO")
print(f"And {count_non_onto_dirs} non-category folders in the repo")

onto_folders = [os.path.join(repo_path,e) for e in onto_classifications]
print(onto_folders)
count_owl = 0
count_ttl = 0
owl_onto_collect = {cl:[] for cl in onto_folders }
ttl_onto_collect = {cl:[] for cl in onto_folders }
for category in onto_folders:
    for (root, dirs, files) in os.walk(category):
        for f in files:
            fullf = os.path.join(root,f)
            if f.endswith(".owl"):
                count_owl=count_owl+1
                owl_onto_collect[category].append(fullf)

            elif f.endswith(".ttl"):
               ttl_onto_collect[category].append(fullf)
               count_ttl = count_ttl+1;

print(f"We find {count_owl} OWL ontologies and {count_ttl} ttl ontologies")
owl_categories = list(owl_onto_collect.keys())
for category in owl_categories:
    if owl_onto_collect[category]:
        print(category)
    for onto in owl_onto_collect[category]:
        print(onto)

ttl_categories = list(ttl_onto_collect.keys())
for category in ttl_categories:
    if ttl_onto_collect[category]:
        print(category)
    for onto in ttl_onto_collect[category]:
        print(onto)


experiment_setup= {
    "onto_name": "",
    "onto_format" :"",
    "onto_path": "",
    "onto_class": ""

}
#TODO the code doesn't work if one of the folders/ categories is missing, and it should
all_onto_collect = dict()
for category, ontology_list in owl_onto_collect.items():
    all_onto_collect[category] = ontology_list
for category, ontology_list in ttl_onto_collect.items():
    if category in all_onto_collect.keys():
        all_onto_collect[category] = all_onto_collect[category] + ontology_list
    else:
        all_onto_collect[category] = ontology_list
print(all_onto_collect)
experiment_config = {}
count_experiment = 0
for category_path, ontolist in all_onto_collect.items():
    category = os.path.basename(category_path)
    if ontolist:
        for onto in ontolist:
            count_experiment+=1
            tmp_experiment_setup = copy.deepcopy(experiment_setup)
            tmp_experiment_setup["onto_name"] = os.path.basename(onto)
            tmp_experiment_setup["onto_path"] = onto
            tmp_experiment_setup["onto_class"] = category
            if onto.endswith(".owl"):
                tmp_experiment_setup["onto_format"] = "owl"
            elif onto.endswith(".ttl"):
                tmp_experiment_setup["onto_format"] = "ttl"
            else:
                raise(Exception)
            exp_code = "experiment" + str(count_experiment)
            experiment_config[exp_code] = tmp_experiment_setup





outpath = "/home/valentina/git-repos/data-repos/test_diso_out/mini_sample.json"
json_str = json.dumps(experiment_config, indent=4)
with open(outpath, "w") as f:
    f.write(json_str)